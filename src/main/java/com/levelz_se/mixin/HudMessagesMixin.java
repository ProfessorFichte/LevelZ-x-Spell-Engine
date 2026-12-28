package com.levelz_se.mixin;

import com.levelz_se.casting.CastingGate;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.spell_engine.client.SpellEngineClient;
import net.spell_engine.client.gui.HudMessages;
import net.spell_engine.internals.casting.SpellCast;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = HudMessages.class, remap = false)
public abstract class HudMessagesMixin {
    @Shadow private boolean attemptDisplayed;

    @Inject(method = "castAttemptError", at = @At("HEAD"), cancellable = true)
    private void levelz_se$showRequiredLevel(SpellCast.Attempt attempt, CallbackInfo ci) {
        if (!CastingGate.isLevelBlock(attempt)) {
            return;
        }
        ci.cancel();
        Text reason = CastingGate.lastClientBlock();
        if (attemptDisplayed || reason == null) {
            return;
        }
        attemptDisplayed = true;
        if (SpellEngineClient.config.showSpellCastErrors) {
            ((HudMessages) (Object) this).error(reason.copy().formatted(Formatting.RED));
        }
    }
}
