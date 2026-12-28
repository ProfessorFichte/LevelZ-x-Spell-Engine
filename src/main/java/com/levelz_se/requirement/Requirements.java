package com.levelz_se.requirement;

import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;
import net.spell_engine.api.spell.Spell;

import java.util.Map;

public final class Requirements {

    private static Map<Identifier, SpellRequirements> server = Map.of();
    private static Map<Identifier, SpellRequirements> client = Map.of();
    private static SyncedSettings remoteSettings;

    private Requirements() {
    }

    public static SpellRequirements get(boolean clientSide, RegistryEntry<Spell> spell) {
        Map<Identifier, SpellRequirements> map = clientSide ? client : server;
        return spell.getKey().map(RegistryKey::getValue).map(map::get).orElse(SpellRequirements.EMPTY);
    }

    public static Map<Identifier, SpellRequirements> server() {
        return server;
    }

    public static void setServer(Map<Identifier, SpellRequirements> requirements) {
        server = Map.copyOf(requirements);
    }

    public static SyncedSettings settings(boolean clientSide) {
        SyncedSettings remote = remoteSettings;
        return clientSide && remote != null ? remote : SyncedSettings.local();
    }

    // In singleplayer and for a LAN host both sides share one config,
    // so a change in the config screen has to work without a new sync.
    public static void setClient(Map<Identifier, SpellRequirements> requirements, SyncedSettings settings, boolean ownServer) {
        client = Map.copyOf(requirements);
        remoteSettings = ownServer ? null : settings;
    }

    public static void clearClient() {
        client = Map.of();
        remoteSettings = null;
    }
}
