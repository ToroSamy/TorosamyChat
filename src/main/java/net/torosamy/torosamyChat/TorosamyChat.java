package net.torosamy.torosamyChat;

import net.torosamy.torosamyChat.api.TorosamyChatAPI;
import net.torosamy.torosamyChat.bridge.BridgeChannel;
import net.torosamy.torosamyChat.bridge.BridgeClient;
import net.torosamy.torosamyChat.utils.CommandUtil;
import net.torosamy.torosamyChat.utils.ListenerUtil;
import net.torosamy.torosamyChat.utils.ConfigUtil;
import net.torosamy.torosamyCore.utils.MessageUtil;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public final class TorosamyChat extends JavaPlugin {
    private static TorosamyChat instance;
    

    @Override
    public void onEnable() {
        instance = this;

        ConfigUtil.initConfig();
        ConfigUtil.reloadConfig();
        CommandUtil.registerCommand();
        ListenerUtil.registerListener();
        TorosamyChatAPI.reloadChannels();
        TorosamyChatAPI.reloadToggles();

        BridgeClient.getInstance().addListener(BridgeChannel.instance);
        if (ConfigUtil.mainConfig.bungee.enabled) {
            BridgeClient.getInstance().start();
        }

        Bukkit.getConsoleSender().sendMessage(MessageUtil.component("&b[服务器娘]&a插件 &eTorosamyChat &a成功开启喵~"));
    }

    @Override
    public void onDisable() {
        BridgeClient.getInstance().stop();
        BridgeClient.getInstance().removeListener(BridgeChannel.instance);
        ConfigUtil.saveConfig();
        TorosamyChatAPI.saveToggles();
        Bukkit.getConsoleSender().sendMessage(MessageUtil.component("&b[服务器娘]&c插件 &eTorosamyChat &c成功关闭喵~"));
        Bukkit.getConsoleSender().sendMessage(MessageUtil.component("&b[服务器娘]&c作者 &eTorosamy|yweiyang"));
    }

    public static TorosamyChat getInstance() {
        return instance;
    }

}
