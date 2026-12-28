package com.levelz_se.casting;

import com.levelz_se.requirement.Requirements;
import com.levelz_se.requirement.SpellRequirements;
import com.levelz_se.requirement.SyncedSettings;
import net.levelz.access.LevelManagerAccess;
import net.levelz.level.LevelManager;
import net.levelz.level.PlayerSkill;
import net.levelz.level.Skill;
import net.levelz.level.restriction.PlayerRestriction;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.spell_engine.api.spell.Spell;
import net.spell_engine.internals.casting.SpellCast;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public final class CastingGate {

    // Spell Engine has no "not allowed" result, so a blocked cast is reported as on cooldown.
    // This instance tells it apart from a real cooldown, so the HUD can show the level instead.
    private static final SpellCast.Attempt.OnCooldownInfo LEVEL_BLOCK = new SpellCast.Attempt.OnCooldownInfo();

    private static Text lastClientBlock;

    private CastingGate() {
    }

    public static Optional<Text> blockingReason(PlayerEntity player, ItemStack usedStack, RegistryEntry<Spell> spell) {
        // Triggered passives go through the same cast check and must never be blocked.
        if (spell.value().type != Spell.Type.ACTIVE) {
            return Optional.empty();
        }
        boolean clientSide = player.getWorld().isClient;
        SyncedSettings settings = Requirements.settings(clientSide);
        if (settings.creativeBypass() && player.isCreative()) {
            return Optional.empty();
        }
        LevelManager levelManager = ((LevelManagerAccess) player).getLevelManager();
        if (settings.restrictCastingByWeaponLevel()) {
            Optional<Text> weapon = unmetWeapon(player.getMainHandStack(), levelManager)
                    .or(() -> unmetWeapon(player.getOffHandStack(), levelManager))
                    .or(() -> unmetWeapon(usedStack, levelManager));
            if (weapon.isPresent()) {
                return weapon;
            }
        }
        return unmetSpell(Requirements.get(clientSide, spell), levelManager);
    }

    private static Optional<Text> unmetWeapon(ItemStack stack, LevelManager levelManager) {
        if (stack == null || stack.isEmpty()) {
            return Optional.empty();
        }
        PlayerRestriction restriction = LevelManager.ITEM_RESTRICTIONS.get(Registries.ITEM.getRawId(stack.getItem()));
        if (restriction == null) {
            return Optional.empty();
        }
        for (Map.Entry<Integer, Integer> entry : restriction.getSkillLevelRestrictions().entrySet()) {
            Skill skill = LevelManager.SKILLS.get(entry.getKey());
            if (skill != null && skillLevel(levelManager, skill) < entry.getValue()) {
                return Optional.of(Text.translatable("hud.levelz_se.needs_weapon", skillLevelText(skill, entry.getValue()), stack.getName()));
            }
        }
        return Optional.empty();
    }

    private static Optional<Text> unmetSpell(SpellRequirements requirements, LevelManager levelManager) {
        MutableText missing = Text.empty();
        boolean blocked = false;
        for (Map.Entry<String, Integer> entry : requirements.allOf().entrySet()) {
            Skill skill = findSkill(entry.getKey());
            if (skill != null && skillLevel(levelManager, skill) < entry.getValue()) {
                if (blocked) {
                    missing.append(Text.translatable("text.levelz_se.and"));
                }
                missing.append(skillLevelText(skill, entry.getValue()));
                blocked = true;
            }
        }
        if (blocked) {
            return Optional.of(Text.translatable("hud.levelz_se.needs", missing));
        }
        for (List<Map<String, Integer>> choices : requirements.anyOf()) {
            if (!isAnyMet(choices, levelManager)) {
                return Optional.of(Text.translatable("hud.levelz_se.needs", describeChoices(choices)));
            }
        }
        return Optional.empty();
    }

    public static boolean isMet(String skillKey, int level, LevelManager levelManager) {
        Skill skill = findSkill(skillKey);
        return skill == null || skillLevel(levelManager, skill) >= level;
    }

    public static boolean isAnyMet(List<Map<String, Integer>> choices, LevelManager levelManager) {
        return choices.stream().anyMatch(group -> group.entrySet().stream().allMatch(entry -> isMet(entry.getKey(), entry.getValue(), levelManager)));
    }

    public static Optional<Text> describe(String skillKey, int level) {
        Skill skill = findSkill(skillKey);
        return skill == null ? Optional.empty() : Optional.of(skillLevelText(skill, level));
    }

    public static Text describeChoices(List<Map<String, Integer>> choices) {
        MutableText text = Text.empty();
        for (int i = 0; i < choices.size(); i++) {
            if (i > 0) {
                text.append(Text.translatable("text.levelz_se.or"));
            }
            MutableText group = Text.empty();
            boolean first = true;
            for (Map.Entry<String, Integer> entry : choices.get(i).entrySet()) {
                Optional<Text> part = describe(entry.getKey(), entry.getValue());
                if (part.isEmpty()) {
                    continue;
                }
                if (!first) {
                    group.append(Text.translatable("text.levelz_se.and"));
                }
                group.append(part.get());
                first = false;
            }
            text.append(group);
        }
        return text;
    }

    private static Text skillLevelText(Skill skill, int level) {
        return Text.translatable("text.levelz_se.skill_level", skill.getText(), level);
    }

    public static SpellCast.Attempt blockedAttempt(PlayerEntity player, Text reason) {
        if (player.getWorld().isClient) {
            lastClientBlock = reason;
        }
        return SpellCast.Attempt.failOnCooldown(LEVEL_BLOCK);
    }

    public static boolean isLevelBlock(SpellCast.Attempt attempt) {
        return attempt.onCooldown() == LEVEL_BLOCK;
    }

    public static Text lastClientBlock() {
        return lastClientBlock;
    }

    // LevelZ's own getSkillLevel throws when the player has no entry for that skill yet,
    // which happens on old saves after a datapack adds a skill.
    private static int skillLevel(LevelManager levelManager, Skill skill) {
        PlayerSkill playerSkill = levelManager.getPlayerSkills().get(skill.getId());
        return playerSkill == null ? 0 : playerSkill.getLevel();
    }

    private static Skill findSkill(String key) {
        for (Skill skill : LevelManager.SKILLS.values()) {
            if (skill.getKey().equals(key)) {
                return skill;
            }
        }
        return null;
    }
}
