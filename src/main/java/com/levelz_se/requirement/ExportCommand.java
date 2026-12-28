package com.levelz_se.requirement;

import com.levelz_se.LevelZXSpellEngine;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.text.Text;

import java.io.IOException;

public final class ExportCommand {

    private ExportCommand() {
    }

    public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
        dispatcher.register(CommandManager.literal(LevelZXSpellEngine.MOD_ID)
                .requires(source -> source.hasPermissionLevel(2))
                .then(CommandManager.literal("export").executes(ExportCommand::export)));
    }

    private static int export(CommandContext<ServerCommandSource> context) {
        UserRequirements current = RequirementLoader.current();
        try {
            current.write(UserRequirements.EXPORT_FILE_NAME);
        } catch (IOException e) {
            LevelZXSpellEngine.LOGGER.error("Couldn't write {}", UserRequirements.EXPORT_FILE_NAME, e);
            context.getSource().sendError(Text.translatable("command.levelz_se.export.failed"));
            return 0;
        }
        int count = current.spells().size();
        context.getSource().sendFeedback(() -> Text.translatable("command.levelz_se.export", count, "config/" + UserRequirements.EXPORT_FILE_NAME), true);
        return count;
    }
}
