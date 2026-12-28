package com.levelz_se.requirement;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import java.util.List;
import java.util.Map;

public record SpellRule(boolean replace, List<String> spells, Map<String, Integer> skills, List<Map<String, Integer>> anyOf) {

    public static final Codec<Map<String, Integer>> SKILL_LEVELS = Codec.unboundedMap(Codec.STRING, Codec.INT);

    public static final Codec<SpellRule> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.BOOL.optionalFieldOf("replace", false).forGetter(SpellRule::replace),
            Codec.STRING.listOf().fieldOf("spells").forGetter(SpellRule::spells),
            SKILL_LEVELS.optionalFieldOf("skills", Map.of()).forGetter(SpellRule::skills),
            SKILL_LEVELS.listOf().optionalFieldOf("any_of", List.of()).forGetter(SpellRule::anyOf)
    ).apply(instance, SpellRule::new));

    public SpellRequirements toRequirements() {
        return new SpellRequirements(skills, anyOf.isEmpty() ? List.of() : List.of(anyOf));
    }
}
