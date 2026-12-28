package com.levelz_se.requirement;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.levelz_se.LevelZXSpellEngine;
import com.mojang.serialization.Codec;
import com.mojang.serialization.JsonOps;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import java.util.Optional;

public record UserRequirements(Map<String, Map<String, Integer>> tiers, Map<String, Map<String, Integer>> spells) {

    public static final String FILE_NAME = "levelz_se_requirements.json";
    public static final String EXPORT_FILE_NAME = "levelz_se_requirements_export.json";

    public static final UserRequirements EMPTY = new UserRequirements(Map.of(), Map.of());

    private static final Codec<Map<String, Map<String, Integer>>> ENTRIES = Codec.unboundedMap(Codec.STRING, SpellRule.SKILL_LEVELS);

    private static final Codec<UserRequirements> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            ENTRIES.optionalFieldOf("tiers").xmap(tiers -> tiers.orElse(Map.of()), Optional::of).forGetter(UserRequirements::tiers),
            ENTRIES.optionalFieldOf("spells").xmap(spells -> spells.orElse(Map.of()), Optional::of).forGetter(UserRequirements::spells)
    ).apply(instance, UserRequirements::new));

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    public static UserRequirements load(UserRequirements previous) {
        Path file = FabricLoader.getInstance().getConfigDir().resolve(FILE_NAME);
        try {
            if (Files.notExists(file)) {
                EMPTY.write(FILE_NAME);
                return EMPTY;
            }
            JsonElement json = JsonParser.parseString(Files.readString(file));
            return CODEC.parse(JsonOps.INSTANCE, json).getOrThrow();
        } catch (Exception e) {
            LevelZXSpellEngine.LOGGER.error("Couldn't read {}, keeping the last working values", file, e);
            return previous;
        }
    }

    public Path write(String fileName) throws IOException {
        Path file = FabricLoader.getInstance().getConfigDir().resolve(fileName);
        Files.writeString(file, GSON.toJson(CODEC.encodeStart(JsonOps.INSTANCE, this).getOrThrow()));
        return file;
    }
}
