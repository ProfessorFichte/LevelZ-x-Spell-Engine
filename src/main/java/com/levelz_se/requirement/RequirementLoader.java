package com.levelz_se.requirement;

import com.google.gson.JsonParser;
import com.levelz_se.LevelZXSpellEngine;
import com.levelz_se.config.LevelZSpellEngineConfig;
import com.levelz_se.network.SyncRequirementsPayload;
import com.mojang.serialization.Codec;
import com.mojang.serialization.JsonOps;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.fabricmc.fabric.api.resource.SimpleSynchronousResourceReloadListener;
import net.levelz.level.LevelManager;
import net.levelz.level.Skill;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.resource.Resource;
import net.minecraft.resource.ResourceManager;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.Identifier;
import net.spell_engine.api.spell.Spell;
import net.spell_engine.api.spell.registry.SpellRegistry;

import java.io.Reader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.stream.Collectors;

public final class RequirementLoader implements SimpleSynchronousResourceReloadListener {

    public static final String SPELL_RULE_DIRECTORY = "levelz_se/spell_requirement";
    public static final String TIER_RULE_DIRECTORY = "levelz_se/tier_requirement";

    private static final int TIER = 0;
    private static final int TAG = 1;
    private static final int DIRECT = 2;

    private static Map<Identifier, SpellRule> spellRules = Map.of();
    private static Map<Identifier, TierRule> tierRules = Map.of();
    private static UserRequirements userRequirements = UserRequirements.EMPTY;

    @Override
    public Identifier getFabricId() {
        return LevelZXSpellEngine.id("spell_requirements");
    }

    @Override
    public void reload(ResourceManager manager) {
        LevelZXSpellEngine.reloadConfig();
        userRequirements = UserRequirements.load(userRequirements);
        spellRules = load(manager, SPELL_RULE_DIRECTORY, SpellRule.CODEC);
        tierRules = load(manager, TIER_RULE_DIRECTORY, TierRule.CODEC);
    }

    private static <T> Map<Identifier, T> load(ResourceManager manager, String directory, Codec<T> codec) {
        Map<Identifier, T> rules = new LinkedHashMap<>();
        boolean builtIn = LevelZXSpellEngine.config().builtInRequirements;
        for (Map.Entry<Identifier, Resource> file : manager.findResources(directory, id -> id.getPath().endsWith(".json")).entrySet()) {
            if (!builtIn && file.getValue().getPackId().equals(LevelZXSpellEngine.MOD_ID)) {
                continue;
            }
            try (Reader reader = file.getValue().getReader()) {
                codec.parse(JsonOps.INSTANCE, JsonParser.parseReader(reader))
                        .resultOrPartial(error -> LevelZXSpellEngine.LOGGER.error("Skipping {}: {}", file.getKey(), error))
                        .ifPresent(rule -> rules.put(file.getKey(), rule));
            } catch (Exception e) {
                LevelZXSpellEngine.LOGGER.error("Couldn't read {}", file.getKey(), e);
            }
        }
        return rules;
    }

    private record Contribution(int precedence, boolean replace, SpellRequirements requirements) {
    }

    private record Matcher(Set<Identifier> ids, List<TagKey<Spell>> tags) {

        static Matcher of(Object file, List<String> entries) {
            Set<Identifier> ids = new HashSet<>();
            List<TagKey<Spell>> tags = new ArrayList<>();
            for (String entry : entries) {
                boolean tag = entry.startsWith("#");
                Identifier id = Identifier.tryParse(tag ? entry.substring(1) : entry);
                if (id == null) {
                    LevelZXSpellEngine.LOGGER.warn("Invalid spell id '{}' in {}", entry, file);
                } else if (tag) {
                    tags.add(TagKey.of(SpellRegistry.KEY, id));
                } else {
                    ids.add(id);
                }
            }
            return new Matcher(ids, tags);
        }

        int match(RegistryEntry.Reference<Spell> spell) {
            if (ids.contains(spell.registryKey().getValue())) {
                return DIRECT;
            }
            return tags.stream().anyMatch(spell::isIn) ? TAG : -1;
        }
    }

    public static void resolve(MinecraftServer server) {
        LevelZSpellEngineConfig config = LevelZXSpellEngine.config();
        Registry<Spell> registry = server.getRegistryManager().get(SpellRegistry.KEY);
        warnUnknownSkills();

        Map<Identifier, List<Contribution>> contributions = new HashMap<>();
        if (config.spellRequirements) {
            spellRules.forEach((file, rule) -> {
                Matcher matcher = Matcher.of(file, rule.spells());
                SpellRequirements requirements = rule.toRequirements();
                registry.streamEntries().forEach(spell -> {
                    int precedence = matcher.match(spell);
                    if (precedence >= 0) {
                        contributions.computeIfAbsent(spell.registryKey().getValue(), id -> new ArrayList<>())
                                .add(new Contribution(precedence, rule.replace(), requirements));
                    }
                });
            });
        }
        if (config.tierRequirements) {
            tierRules.forEach((file, shipped) -> {
                TierRule rule = withUserTiers(shipped);
                Matcher matcher = Matcher.of(file, rule.spells());
                registry.streamEntries().forEach(spell -> {
                    Spell value = spell.value();
                    if (value.type != Spell.Type.ACTIVE) {
                        return;
                    }
                    boolean schoolMatch = value.school != null && rule.schools().contains(value.school.id);
                    int level = rule.levelFor(value.tier);
                    if (level > 0 && (schoolMatch || matcher.match(spell) >= 0)) {
                        contributions.computeIfAbsent(spell.registryKey().getValue(), id -> new ArrayList<>())
                                .add(new Contribution(TIER, false, new SpellRequirements(Map.of(rule.skill(), level), List.of())));
                    }
                });
            });
        }

        Map<Identifier, SpellRequirements> resolved = new HashMap<>();
        contributions.forEach((spell, parts) -> {
            List<Contribution> kept = parts;
            if (kept.stream().anyMatch(Contribution::replace)) {
                kept = kept.stream().filter(Contribution::replace).toList();
            }
            if (config.mergeMode == LevelZSpellEngineConfig.MergeMode.MOST_SPECIFIC) {
                int best = kept.stream().mapToInt(Contribution::precedence).max().orElse(TIER);
                kept = kept.stream().filter(part -> part.precedence() == best).toList();
            }
            SpellRequirements merged = SpellRequirements.merge(kept.stream().map(Contribution::requirements).toList());
            if (!merged.isEmpty()) {
                resolved.put(spell, merged);
            }
        });
        applyUserSpells(registry, resolved);
        resolved.keySet().removeIf(id -> registry.get(id).type != Spell.Type.ACTIVE);
        Requirements.setServer(resolved);
        LevelZXSpellEngine.LOGGER.info("Loaded skill requirements for {} spells", resolved.size());
    }

    private static TierRule withUserTiers(TierRule rule) {
        Map<String, Integer> tiers = userRequirements.tiers().get(rule.skill());
        return tiers == null ? rule : new TierRule(rule.spells(), rule.schools(), rule.skill(), tiers);
    }

    private static void applyUserSpells(Registry<Spell> registry, Map<Identifier, SpellRequirements> resolved) {
        String file = UserRequirements.FILE_NAME;
        for (int precedence : new int[]{TAG, DIRECT}) {
            userRequirements.spells().forEach((entry, skills) -> {
                if (entry.startsWith("#") != (precedence == TAG)) {
                    return;
                }
                Matcher matcher = Matcher.of(file, List.of(entry));
                List<Identifier> matches = registry.streamEntries().filter(spell -> matcher.match(spell) >= 0)
                        .map(spell -> spell.registryKey().getValue()).toList();
                if (matches.isEmpty()) {
                    LevelZXSpellEngine.LOGGER.warn("'{}' in {} matches no spell", entry, file);
                }
                for (Identifier spell : matches) {
                    if (skills.isEmpty()) {
                        resolved.remove(spell);
                    } else {
                        resolved.put(spell, new SpellRequirements(skills, List.of()));
                    }
                }
            });
        }
    }

    public static UserRequirements current() {
        Map<String, Map<String, Integer>> tiers = new TreeMap<>();
        if (LevelZXSpellEngine.config().tierRequirements) {
            tierRules.values().forEach(rule -> tiers.putIfAbsent(rule.skill(), new TreeMap<>(withUserTiers(rule).tiers())));
        }
        Map<String, Map<String, Integer>> spells = new TreeMap<>();
        Requirements.server().forEach((spell, requirements) -> {
            if (requirements.anyOf().isEmpty()) {
                spells.put(spell.toString(), new TreeMap<>(requirements.allOf()));
            } else {
                LevelZXSpellEngine.LOGGER.info("{} uses any_of and is left out of the export", spell);
            }
        });
        return new UserRequirements(tiers, spells);
    }

    private static void warnUnknownSkills() {
        Set<String> known = LevelManager.SKILLS.values().stream().map(Skill::getKey).collect(Collectors.toSet());
        spellRules.forEach((file, rule) -> {
            rule.skills().keySet().stream().filter(skill -> !known.contains(skill))
                    .forEach(skill -> LevelZXSpellEngine.LOGGER.warn("Unknown LevelZ skill '{}' in {}", skill, file));
            rule.anyOf().forEach(group -> group.keySet().stream().filter(skill -> !known.contains(skill))
                    .forEach(skill -> LevelZXSpellEngine.LOGGER.warn("Unknown LevelZ skill '{}' in {}", skill, file)));
        });
        userRequirements.spells().values().stream().flatMap(skills -> skills.keySet().stream()).distinct().filter(skill -> !known.contains(skill))
                .forEach(skill -> LevelZXSpellEngine.LOGGER.warn("Unknown LevelZ skill '{}' in {}", skill, UserRequirements.FILE_NAME));
        userRequirements.tiers().keySet().stream().filter(skill -> !known.contains(skill))
                .forEach(skill -> LevelZXSpellEngine.LOGGER.warn("Unknown LevelZ skill '{}' in {}", skill, UserRequirements.FILE_NAME));
        tierRules.forEach((file, rule) -> {
            if (!known.contains(rule.skill())) {
                LevelZXSpellEngine.LOGGER.warn("Unknown LevelZ skill '{}' in {}", rule.skill(), file);
            }
        });
    }

    public static void sync(ServerPlayerEntity player) {
        if (ServerPlayNetworking.canSend(player, SyncRequirementsPayload.ID)) {
            ServerPlayNetworking.send(player, SyncRequirementsPayload.current());
        }
    }

    public static void syncAll(MinecraftServer server) {
        server.getPlayerManager().getPlayerList().forEach(RequirementLoader::sync);
    }
}
