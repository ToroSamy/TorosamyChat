package net.torosamy.torosamyChat.utils;

import net.torosamy.torosamyChat.TorosamyChat;
import net.torosamy.torosamyChat.commands.AdminCommands;
import net.torosamy.torosamyChat.commands.PlayerCommands;
import net.torosamy.torosamyCore.commands.CommandManager;


public class CommandUtil {
    private static final CommandManager commandManager = new CommandManager(TorosamyChat.getInstance());

    public static final AdminCommands ADMIN_COMMANDS = new AdminCommands();
    public static final PlayerCommands PLAYER_COMMANDS = new PlayerCommands();

    public static void registerCommand() {
        commandManager.annotationParser.parse(ADMIN_COMMANDS);
        commandManager.annotationParser.parse(PLAYER_COMMANDS);
    }
}
