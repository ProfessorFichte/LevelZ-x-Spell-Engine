package com.levelz_se;

import com.levelz_se.casting.CastingGate;
import com.levelz_se.config.LevelZSpellEngineConfig;
import com.levelz_se.network.SyncRequirementsPayload;
import com.levelz_se.requirement.ExportCommand;
import com.levelz_se.requirement.RequirementLoader;
import me.shedaniel.autoconfig.AutoConfig;
import me.shedaniel.autoconfig.ConfigHolder;
import me.shedaniel.autoconfig.serializer.GsonConfigSerializer;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.minecraft.resource.ResourceType;
import net.minecraft.util.Identifier;
import net.spell_engine.api.spell.event.SpellEvents;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LevelZXSpellEngine implements ModInitializer {
	public static final String MOD_ID = "levelz_se";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	private static ConfigHolder<LevelZSpellEngineConfig> config;

	@Override
	public void onInitialize() {
		config = AutoConfig.register(LevelZSpellEngineConfig.class, GsonConfigSerializer::new);

		PayloadTypeRegistry.playS2C().register(SyncRequirementsPayload.ID, SyncRequirementsPayload.CODEC);
		ResourceManagerHelper.get(ResourceType.SERVER_DATA).registerReloadListener(new RequirementLoader());

		CommandRegistrationCallback.EVENT.register((dispatcher, registries, environment) -> ExportCommand.register(dispatcher));

		ServerLifecycleEvents.SERVER_STARTED.register(RequirementLoader::resolve);
		ServerLifecycleEvents.END_DATA_PACK_RELOAD.register((server, resourceManager, success) -> {
			if (success) {
				RequirementLoader.resolve(server);
				RequirementLoader.syncAll(server);
			}
		});
		ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> RequirementLoader.sync(handler.getPlayer()));

		// Null means "no opinion" here. Attempt.none() is a real answer that isn't a success,
		// so returning it would stop every cast.
		SpellEvents.CASTING_ATTEMPT.PRE.register(args -> CastingGate.blockingReason(args.caster(), args.itemStack(), args.spell())
				.map(reason -> CastingGate.blockedAttempt(args.caster(), reason))
				.orElse(null));
	}

	public static LevelZSpellEngineConfig config() {
		return config.getConfig();
	}

	public static void reloadConfig() {
		config.load();
	}

	public static Identifier id(String path) {
		return Identifier.of(MOD_ID, path);
	}
}
