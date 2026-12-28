package com.levelz_se.datagen;

import com.levelz_se.LevelZXSpellEngine;
import com.levelz_se.requirement.RequirementLoader;
import com.levelz_se.requirement.SpellRule;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricCodecDataProvider;
import net.minecraft.data.DataOutput;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.util.Identifier;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;

public class SpellRuleProvider extends FabricCodecDataProvider<SpellRule> {

    public SpellRuleProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registries) {
        super(output, registries, DataOutput.OutputType.DATA_PACK, RequirementLoader.SPELL_RULE_DIRECTORY, SpellRule.CODEC);
    }

    @Override
    protected void configure(BiConsumer<Identifier, SpellRule> provider, RegistryWrapper.WrapperLookup registries) {
        provider.accept(LevelZXSpellEngine.id("archers/entangling_roots"),
                rule(true, Map.of("archery", 3, "magic", 2), "archers", "entangling_roots"));
        add(provider, "archers", "spirit_wolf", Map.of("archery", 6, "magic", 3), "spirit_wolf");
        add(provider, "archers", "magic_arrow", Map.of("archery", 12, "magic", 6), "magic_arrow");

        add(provider, "wizards", "frost_shield", Map.of("magic", 6, "defense", 3), "frost_shield");

        add(provider, "paladins", "blessed_strikes", Map.of("magic", 3, "melee", 2), "blessed_strikes");
        add(provider, "paladins", "judgement", Map.of("melee", 6, "magic", 3), "judgement");
        add(provider, "paladins", "divine_protection", Map.of("magic", 6, "defense", 3), "divine_protection");
        add(provider, "paladins", "barrier", Map.of("magic", 12, "defense", 6), "barrier");
        add(provider, "paladins", "battle_banner", Map.of("magic", 12, "melee", 6), "battle_banner");

        add(provider, "rogues", "shadow_step", Map.of("melee", 6, "agility", 3), "shadow_step");
        add(provider, "rogues", "vanish_and_mutilate", Map.of("melee", 12, "agility", 6), "vanish", "mutilate");
        add(provider, "rogues", "last_stand", Map.of("melee", 12, "constitution", 6), "last_stand");

        add(provider, "archers_expansion", "alter_ego", Map.of("archery", 12, "agility", 6), "alter_ego");

        add(provider, "bards_rpg", "wardens_paean", Map.of("magic", 6), "wardens_paean");
        add(provider, "bards_rpg", "armys_paeon", Map.of("magic", 12), "armys_paeon");

        add(provider, "elemental_wizards_rpg", "terra_stone_flesh", Map.of("magic", 3, "defense", 2), "terra_stone_flesh");
        add(provider, "elemental_wizards_rpg", "aqua_healing_rain", Map.of("magic", 12, "constitution", 6), "aqua_healing_rain");

        provider.accept(LevelZXSpellEngine.id("forcemaster_rpg/asal"),
                rule(true, Map.of("melee", 12, "magic", 6), "forcemaster_rpg", "asal"));

        add(provider, "witcher_rpg", "whirl", Map.of("melee", 12, "agility", 6), "whirl");
    }

    private static void add(BiConsumer<Identifier, SpellRule> provider, String mod, String file, Map<String, Integer> skills, String... spells) {
        provider.accept(LevelZXSpellEngine.id(mod + "/" + file), rule(false, skills, mod, spells));
    }

    private static SpellRule rule(boolean replace, Map<String, Integer> skills, String mod, String... spells) {
        return new SpellRule(replace, Arrays.stream(spells).map(spell -> mod + ":" + spell).toList(), skills, List.of());
    }

    @Override
    public String getName() {
        return "LevelZ x Spell Engine spell requirements";
    }
}
