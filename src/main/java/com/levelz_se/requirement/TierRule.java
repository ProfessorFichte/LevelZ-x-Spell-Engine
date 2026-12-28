package com.levelz_se.requirement;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.Identifier;

import java.util.List;
import java.util.Map;

public record TierRule(List<String> spells, List<Identifier> schools, String skill, Map<String, Integer> tiers) {

    public static final Codec<TierRule> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.STRING.listOf().optionalFieldOf("spells", List.of()).forGetter(TierRule::spells),
            Identifier.CODEC.listOf().optionalFieldOf("schools", List.of()).forGetter(TierRule::schools),
            Codec.STRING.fieldOf("skill").forGetter(TierRule::skill),
            Codec.unboundedMap(Codec.STRING, Codec.INT).fieldOf("tiers").forGetter(TierRule::tiers)
    ).apply(instance, TierRule::new));

    public int levelFor(int tier) {
        int level = 0;
        int bestTier = Integer.MIN_VALUE;
        for (Map.Entry<String, Integer> entry : tiers.entrySet()) {
            int entryTier;
            try {
                entryTier = Integer.parseInt(entry.getKey());
            } catch (NumberFormatException e) {
                continue;
            }
            if (entryTier <= tier && entryTier > bestTier) {
                bestTier = entryTier;
                level = entry.getValue();
            }
        }
        return level;
    }
}
