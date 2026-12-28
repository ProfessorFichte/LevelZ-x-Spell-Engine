package com.levelz_se.network;

import com.levelz_se.LevelZXSpellEngine;
import com.levelz_se.requirement.Requirements;
import com.levelz_se.requirement.SpellRequirements;
import com.levelz_se.requirement.SyncedSettings;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

import java.util.Map;

public record SyncRequirementsPayload(Map<Identifier, SpellRequirements> requirements, SyncedSettings settings) implements CustomPayload {

    public static final Id<SyncRequirementsPayload> ID = new Id<>(LevelZXSpellEngine.id("sync_requirements"));

    private static final Codec<SyncRequirementsPayload> DATA_CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.unboundedMap(Identifier.CODEC, SpellRequirements.CODEC).fieldOf("requirements").forGetter(SyncRequirementsPayload::requirements),
            SyncedSettings.CODEC.fieldOf("settings").forGetter(SyncRequirementsPayload::settings)
    ).apply(instance, SyncRequirementsPayload::new));

    public static final PacketCodec<RegistryByteBuf, SyncRequirementsPayload> CODEC = PacketCodecs.codec(DATA_CODEC).cast();

    public static SyncRequirementsPayload current() {
        return new SyncRequirementsPayload(Requirements.server(), SyncedSettings.local());
    }

    public void apply(boolean ownServer) {
        Requirements.setClient(requirements, settings, ownServer);
    }

    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }
}
