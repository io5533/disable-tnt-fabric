package io5533.disabletnt;

import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.arguments.FloatArgumentType;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;

import java.io.IOException;

public class DisableTNT implements ModInitializer {
	@Override
	public void onInitialize() {
		if (Config.getInstance().admin_commands) CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
			dispatcher.register(Commands.literal("disabletnt")
					.requires(Commands.hasPermission(Commands.LEVEL_ADMINS))
					.then(Commands.literal("explode")
							.then(Commands.argument("enable", BoolArgumentType.bool())
							.executes(commandContext -> {
								boolean enable = BoolArgumentType.getBool(commandContext, "enable");
								Config.getInstance().explode = enable;
                                commandContext.getSource().sendSystemMessage(
										Component.literal(enable? "explode is now enabled" : "explode is now disabled")
								);
								return 1;
							}))
					)
					.then(Commands.literal("blockblow")
							.then(Commands.argument("enable", BoolArgumentType.bool())
							.executes(commandContext -> {
								boolean enable = BoolArgumentType.getBool(commandContext, "enable");
								Config.getInstance().block_blow = enable;
								commandContext.getSource().sendSystemMessage(
										Component.literal(enable? "block_blow is now enabled" : "block_blow is now disabled")
								);
								return 1;
							}))
					)
					.then(Commands.literal("save")
							.executes(commandContext -> {
                                try {
                                    Config.getInstance().save();
									commandContext.getSource().sendSystemMessage(
											Component.literal("Saved config file.")
									);
                                } catch (IOException e) {
                                    throw new RuntimeException(e);
                                }
								return 1;
							})
					)
			);
		});
	}
}
