package com.levelz_se.datagen;

import com.levelz_se.LevelZXSpellEngine;
import com.levelz_se.requirement.RequirementLoader;
import com.levelz_se.requirement.TierRule;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricCodecDataProvider;
import net.minecraft.data.DataOutput;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.util.Identifier;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;

public class TierRuleProvider extends FabricCodecDataProvider<TierRule> {

    private static final Map<String, Integer> DEFAULT_TIERS = new TreeMap<>(Map.of("1", 1, "2", 3, "3", 6, "4", 12));

    public TierRuleProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registries) {
        super(output, registries, DataOutput.OutputType.DATA_PACK, RequirementLoader.TIER_RULE_DIRECTORY, TierRule.CODEC);
    }

    @Override
    protected void configure(BiConsumer<Identifier, TierRule> provider, RegistryWrapper.WrapperLookup registries) {
        provider.accept(LevelZXSpellEngine.id("magic"), rule("magic", "arcane", "fire", "frost", "healing", "lightning", "soul", "generic",
                "air", "earth", "water", "nature", "sign", "aard", "axii", "igni", "quen", "yrden"));
        provider.accept(LevelZXSpellEngine.id("melee"), rule("melee", "physical_melee", "physical_melee_dual", "rage_melee", "witcher_melee"));
        provider.accept(LevelZXSpellEngine.id("archery"), rule("archery", "physical_ranged", "fire_ranged", "frost_ranged"));
    }

    private static TierRule rule(String skill, String... schools) {
        List<Identifier> ids = Arrays.stream(schools).map(school -> Identifier.of("spell_power", school)).toList();
        return new TierRule(List.of(), ids, skill, DEFAULT_TIERS);
    }

    @Override
    public String getName() {
        return "LevelZ x Spell Engine tier requirements";
    }
}
