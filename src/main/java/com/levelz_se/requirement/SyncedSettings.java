package com.levelz_se.requirement;

import com.levelz_se.LevelZXSpellEngine;
import com.levelz_se.config.LevelZSpellEngineConfig;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

public record SyncedSettings(boolean restrictCastingByWeaponLevel, boolean creativeBypass) {

    public static final Codec<SyncedSettings> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.BOOL.fieldOf("restrict_casting_by_weapon_level").forGetter(SyncedSettings::restrictCastingByWeaponLevel),
            Codec.BOOL.fieldOf("creative_bypass").forGetter(SyncedSettings::creativeBypass)
    ).apply(instance, SyncedSettings::new));

    public static SyncedSettings local() {
        LevelZSpellEngineConfig config = LevelZXSpellEngine.config();
        return new SyncedSettings(config.restrictCastingByWeaponLevel, config.creativeBypass);
    }
}
