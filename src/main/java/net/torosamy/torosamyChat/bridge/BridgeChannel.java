package net.torosamy.torosamyChat.bridge;

import com.google.gson.JsonObject;
import net.kyori.adventure.text.Component;
import net.torosamy.torosamyChat.TorosamyChat;
import net.torosamy.torosamyChat.utils.ConfigUtil;
import net.torosamy.torosamyCore.utils.JsonUtil;
import net.torosamy.torosamyCore.utils.MessageUtil;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.function.Consumer;

public final class BridgeChannel implements Consumer<String> {
    public static final BridgeChannel instance = new BridgeChannel();

    private BridgeChannel() {
    }

    @Override
    public void accept(String json) {
        if (!ConfigUtil.mainConfig.bungee.enabled) {
            return;
        }

        JsonObject root = JsonUtil.getRoot(json);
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

        // 调度回主线程：聊天广播与控制台输出
        Bukkit.getScheduler().runTask(TorosamyChat.getInstance(), () -> {
            Component component = MessageUtil.component(messageText);
            Bukkit.getConsoleSender().sendMessage(component);
            for (Player receiver : Bukkit.getOnlinePlayers()) {
                receiver.sendMessage(component);
            }
        });
    }
}