package com.levelz_se.client;

import com.levelz_se.network.SyncRequirementsPayload;
import com.levelz_se.requirement.Requirements;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;

public class LevelZXSpellEngineClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        ClientPlayNetworking.registerGlobalReceiver(SyncRequirementsPayload.ID, (payload, context) -> payload.apply(context.client().isIntegratedServerRunning()));
        ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> Requirements.clearClient());
    }
}
