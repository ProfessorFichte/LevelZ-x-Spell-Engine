package com.levelz_se.config;

import me.shedaniel.autoconfig.ConfigData;
import me.shedaniel.autoconfig.annotation.Config;
import me.shedaniel.autoconfig.annotation.ConfigEntry;

@Config(name = "levelz_se")
public class LevelZSpellEngineConfig implements ConfigData {

    public boolean restrictCastingByWeaponLevel = true;

    public boolean builtInRequirements = true;

    public boolean spellRequirements = true;

    public boolean tierRequirements = true;

    public boolean creativeBypass = true;

    @ConfigEntry.Gui.EnumHandler(option = ConfigEntry.Gui.EnumHandler.EnumDisplayOption.BUTTON)
    public MergeMode mergeMode = MergeMode.HIGHEST;

    public boolean showMetRequirements = true;

    public enum MergeMode {
        HIGHEST,
        MOST_SPECIFIC
    }
}
