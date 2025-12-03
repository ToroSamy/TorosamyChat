package net.torosamy.torosamyChat;

import net.torosamy.torosamyChat.api.TorosamyChatAPI;
import net.torosamy.torosamyChat.format.Channel;
import net.torosamy.torosamyChat.toggle.Toggle;
import net.torosamy.torosamyChat.utils.ColorUtil;
import net.torosamy.torosamyChat.utils.CommandUtil;
import net.torosamy.torosamyChat.utils.ListenerUtil;
import net.torosamy.torosamyChat.utils.ConfigUtil;
import net.torosamy.torosamyCore.utils.MessageUtil;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public final class TorosamyChat extends JavaPlugin {
    public static TorosamyChat instance;
    
//    public static boolean marryPluginEnabled;
    
    @Override
    public void onEnable() {
        instance = this;
        
//        marryPluginEnabled = Bukkit.getPluginManager().getPlugin("TorosamyMarry").isEnabled();
//        if(marryPluginEnabled) {
//            Bukkit.getConsoleSender().sendMessage(MessageUtil.text("&a[服务器娘]&a插件 &eTorosamyChat &a检测到 &TorosamyMarry &a开启"));
//        } else {
//            Bukkit.getConsoleSender().sendMessage(MessageUtil.text("&a[服务器娘]&c插件 &eTorosamyChat &c检测到 &TorosamyMarry &c未开启"));
//        }
        ConfigUtil.initConfig();
        ConfigUtil.reloadConfig();
        CommandUtil.registerCommand();
        ListenerUtil.registerListener();
        TorosamyChatAPI.reloadChannels();
        TorosamyChatAPI.reloadToggles();
        
        Bukkit.getConsoleSender().sendMessage(MessageUtil.format("&b[服务器娘]&a插件 &eTorosamyChat &a成功开启喵~"));
    }

    @Override
    public void onDisable() {
        ConfigUtil.saveConfig();
        TorosamyChatAPI.saveToggles();
        Bukkit.getConsoleSender().sendMessage(MessageUtil.format("&b[服务器娘]&c插件 &eTorosamyChat &c成功关闭喵~"));
        Bukkit.getConsoleSender().sendMessage(MessageUtil.format("&b[服务器娘]&c作者 &eTorosamy|yweiyang"));
    }
    

}
