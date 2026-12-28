package com.levelz_se.mixin;

import com.levelz_se.LevelZXSpellEngine;
import com.levelz_se.casting.CastingGate;
import com.levelz_se.requirement.Requirements;
import com.levelz_se.requirement.SpellRequirements;
import net.levelz.access.LevelManagerAccess;
import net.levelz.level.LevelManager;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.spell_engine.api.spell.Spell;
import net.spell_engine.client.gui.SpellTooltip;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Mixin(value = SpellTooltip.class, remap = false)
public abstract class SpellTooltipMixin {

    @Inject(method = "addSpellDescription", at = @At("TAIL"))
    private static void levelz_se$addRequirements(RegistryEntry<Spell> spell, PlayerEntity player, ItemStack stack, boolean showDetails, int indent, ArrayList<Text> lines, CallbackInfo ci) {
        if (player == null) {
            return;
        }
        SpellRequirements requirements = Requirements.get(true, spell);
        LevelManager levelManager = ((LevelManagerAccess) player).getLevelManager();
        boolean showMet = LevelZXSpellEngine.config().showMetRequirements;
        String padding = " ".repeat(indent);
        for (Map.Entry<String, Integer> entry : requirements.allOf().entrySet()) {
            boolean met = CastingGate.isMet(entry.getKey(), entry.getValue(), levelManager);
            if (met && !showMet) {
                continue;
            }
            CastingGate.describe(entry.getKey(), entry.getValue()).ifPresent(text -> lines.add(line(padding, text, met)));
        }
        for (List<Map<String, Integer>> choices : requirements.anyOf()) {
            boolean met = CastingGate.isAnyMet(choices, levelManager);
            if (met && !showMet) {
                continue;
            }
            lines.add(line(padding, CastingGate.describeChoices(choices), met));
        }
    }

    private static Text line(String padding, Text requirement, boolean met) {
        return Text.literal(padding).append(Text.translatable("tooltip.levelz_se.requires", requirement).formatted(met ? Formatting.GRAY : Formatting.RED));
    }
}
