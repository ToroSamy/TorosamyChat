package net.torosamy.torosamyChat.listeners;

import com.google.gson.JsonObject;
import net.kyori.adventure.text.Component;
import net.torosamy.torosamyChat.TorosamyChat;
import net.torosamy.torosamyChat.utils.ConfigUtil;
import net.torosamy.torosamyCore.utils.JsonUtil;
import net.torosamy.torosamyCore.utils.MessageUtil;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.messaging.PluginMessageListener;
import org.jspecify.annotations.NonNull;

public final class BridgeChannel implements PluginMessageListener {
    public static final BridgeChannel instance = new BridgeChannel();

    private BridgeChannel() {
    }

    @Override
    public void onPluginMessageReceived(@NonNull String channel, @NonNull Player player, byte @NonNull [] message) {
        if (!ConfigUtil.mainConfig.bungee.enabled) {
            return;
        }

        if (!ConfigUtil.mainConfig.bungee.channel.equals(channel)) {
            return;
        }

        JsonObject root = JsonUtil.getRoot(message);
        if (root == null) {
            return;
        }

        String pluginAction = JsonUtil.readString(root, "plugin");
        if (pluginAction == null || !pluginAction.startsWith(TorosamyChat.getInstance().getName())) {
            return;
        }

        JsonObject params = JsonUtil.readObject(root, "params");
        if (params == null) {
            return;
        }

        String messageText = JsonUtil.readString(params, "message");
        if (messageText == null || messageText.isBlank()) {
            return;
        }


        // 调度回主线程：音效、控制台输出、Bungee 转发
        Bukkit.getScheduler().runTask(TorosamyChat.getInstance(), () -> {
            Component component = MessageUtil.component(messageText);
            Bukkit.getConsoleSender().sendMessage(component);
            for (Player receiver : Bukkit.getOnlinePlayers()) {
                receiver.sendMessage(component);
            }
        });
    }
}