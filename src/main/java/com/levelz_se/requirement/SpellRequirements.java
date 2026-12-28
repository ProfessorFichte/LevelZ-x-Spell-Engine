package com.levelz_se.requirement;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public record SpellRequirements(Map<String, Integer> allOf, List<List<Map<String, Integer>>> anyOf) {

    public static final SpellRequirements EMPTY = new SpellRequirements(Map.of(), List.of());

    public static final Codec<SpellRequirements> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            SpellRule.SKILL_LEVELS.optionalFieldOf("all_of", Map.of()).forGetter(SpellRequirements::allOf),
            SpellRule.SKILL_LEVELS.listOf().listOf().optionalFieldOf("any_of", List.of()).forGetter(SpellRequirements::anyOf)
    ).apply(instance, SpellRequirements::new));

    public boolean isEmpty() {
        return allOf.isEmpty() && anyOf.isEmpty();
    }

    public static SpellRequirements merge(Collection<SpellRequirements> parts) {
        Map<String, Integer> allOf = new LinkedHashMap<>();
        List<List<Map<String, Integer>>> anyOf = new ArrayList<>();
        for (SpellRequirements part : parts) {
            part.allOf.forEach((skill, level) -> allOf.merge(skill, level, Math::max));
            anyOf.addAll(part.anyOf);
        }
        return new SpellRequirements(allOf, anyOf);
    }
}
