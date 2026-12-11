package net.torosamy.torosamyChat.commands;

import net.torosamy.torosamyChat.api.TorosamyChatAPI;
import net.torosamy.torosamyChat.item.DisplayGUI;
import net.torosamy.torosamyChat.utils.ConfigUtil;
import net.torosamy.torosamyCore.menu.MenuHolder;
import net.torosamy.torosamyCore.utils.MessageUtil;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.incendo.cloud.annotations.*;

import java.util.*;

public class AdminCommands {
    @Command(value = "chat reload [toggle]")
    @Permission("torosamychat.admin.reload")
    @CommandDescription("重载TorosamyChat配置文件")
    public void reloadConfig(CommandSender sender, @Argument("toggle")@Default("false") boolean toggle) {
        ConfigUtil.reloadConfig();
        TorosamyChatAPI.reloadChannels();

        if (toggle) {
            TorosamyChatAPI.reloadToggles();
        }
        sender.sendMessage(MessageUtil.component(ConfigUtil.langConfig.reloadMessage));
    }

    @Command(value = "chat channel")
    @Permission("torosamychat.admin.channel")
    @CommandDescription("查看每位玩家所属的频道")
    public void channelList(CommandSender sender) {
        String UNKNOWN_CHANNEL = "unknownChannel";

        Map<String, List<String>> channelNames = new LinkedHashMap<>();
        TorosamyChatAPI.getChannelNames().forEach(ch -> channelNames.put(ch, new ArrayList<>()));
        channelNames.put(UNKNOWN_CHANNEL, new ArrayList<>());

        for (Player player : Bukkit.getOnlinePlayers()) {
            String channel = TorosamyChatAPI.getToggle(player).getChannelName();
            if (!channelNames.containsKey(channel)) {
                channel = UNKNOWN_CHANNEL;
            }
            channelNames.get(channel).add(player.getName());
        }

        channelNames.forEach((name, list) -> sender.sendMessage(name + ": " + String.join(",", list)));
    }

    @Command(value = "chat mute <player>")
    @Permission("torosamychat.admin.mute")
    @CommandDescription("禁言玩家")
    public void mutePlayer(CommandSender sender, @Argument("player") Player player) {
        if (TorosamyChatAPI.getToggle(player).toggleMute()) {
            sender.sendMessage(MessageUtil.component(ConfigUtil.langConfig.mute.replace("%target%", player.getName())));
            return;
        }

        sender.sendMessage(MessageUtil.component(ConfigUtil.langConfig.neverMute.replace("%target%", player.getName())));
    }

    @Command(value = "chat save")
    @Permission("torosamychat.admin.save")
    @CommandDescription("保存toggle到文件中")
    public void mutePlayer(CommandSender sender) {
        TorosamyChatAPI.saveToggles();
    }

    @Command(value = "chat clear")
    @Permission("torosamychat.admin.clear")
    @CommandDescription("清除所有容器")
    public void clear(CommandSender sender) {
        MenuHolder.clearMenus(DisplayGUI.class);
    }
}
