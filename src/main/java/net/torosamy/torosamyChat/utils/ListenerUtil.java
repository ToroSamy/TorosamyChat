package net.torosamy.torosamyChat.utils;

import net.torosamy.torosamyChat.TorosamyChat;
import net.torosamy.torosamyChat.listeners.ChatFormatListener;
import net.torosamy.torosamyChat.listeners.UpdateListener;

public class ListenerUtil {
    public static void registerListener() {
        TorosamyChat.getInstance().getServer().getPluginManager().registerEvents(new ChatFormatListener(), TorosamyChat.getInstance());
        TorosamyChat.getInstance().getServer().getPluginManager().registerEvents(new UpdateListener(), TorosamyChat.getInstance());
    }
}
