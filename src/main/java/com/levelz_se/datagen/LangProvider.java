package com.levelz_se.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.registry.RegistryWrapper;

import java.util.concurrent.CompletableFuture;

public class LangProvider extends FabricLanguageProvider {

    public LangProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registries) {
        super(output, registries);
    }

    @Override
    public void generateTranslations(RegistryWrapper.WrapperLookup registries, TranslationBuilder builder) {
        builder.add("hud.levelz_se.needs", "Needs %s");
        builder.add("hud.levelz_se.needs_weapon", "Needs %s to cast with %s");
        builder.add("tooltip.levelz_se.requires", "Requires %s");
        builder.add("text.levelz_se.skill_level", "%s Level %s");
        builder.add("text.levelz_se.and", " and ");
        builder.add("text.levelz_se.or", " or ");
        builder.add("command.levelz_se.export", "Exported the requirements of %s spells to %s");
        builder.add("command.levelz_se.export.failed", "Couldn't write the export, check the log");

        String option = "text.autoconfig.levelz_se.option.";
        builder.add("text.autoconfig.levelz_se.title", "LevelZ x Spell Engine");
        builder.add(option + "restrictCastingByWeaponLevel", "Block casting while holding a weapon you can't use yet");
        builder.add(option + "builtInRequirements", "Use the requirements that come with this mod");
        builder.add(option + "spellRequirements", "Use spell requirement files");
        builder.add(option + "tierRequirements", "Use tier requirement files");
        builder.add(option + "creativeBypass", "Creative mode ignores requirements");
        builder.add(option + "mergeMode", "When several rules match a spell");
        builder.add(option + "showMetRequirements", "Show requirements you already meet in tooltips");
    }
}
