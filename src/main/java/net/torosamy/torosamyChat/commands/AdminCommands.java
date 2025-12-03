package net.torosamy.torosamyChat.commands;

import net.torosamy.torosamyChat.api.TorosamyChatAPI;
import net.torosamy.torosamyChat.format.Channel;
import net.torosamy.torosamyChat.item.ItemDisplayHolder;
import net.torosamy.torosamyChat.toggle.Toggle;
import net.torosamy.torosamyChat.utils.ConfigUtil;
import net.torosamy.torosamyCore.utils.MessageUtil;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.incendo.cloud.annotations.Argument;
import org.incendo.cloud.annotations.Command;
import org.incendo.cloud.annotations.CommandDescription;
import org.incendo.cloud.annotations.Permission;

public class AdminCommands {
    @Command(value = "chat reload")
    @Permission("torosamychat.admin.reload")
    @CommandDescription("重载TorosamyChat配置文件")
    public void reloadConfig(CommandSender sender) {
        ConfigUtil.reloadConfig();
        TorosamyChatAPI.reloadChannels();
        TorosamyChatAPI.reloadToggles();
        sender.sendMessage(MessageUtil.format(ConfigUtil.langConfig.reloadMessage));
    }

    @Command(value = "chat channel")
    @Permission("torosamychat.admin.channel")
    @CommandDescription("查看每位玩家所属的频道")
    public void channelList(CommandSender sender) {
        TorosamyChatAPI.getChannels().forEach(channel -> {
            StringBuilder stringBuilder = new StringBuilder(channel.getName() + ": ");
            Bukkit.getOnlinePlayers().forEach(player -> {
                Toggle toggle = TorosamyChatAPI.getToggle(player);
                if (toggle.getChannelName().equals(channel.getName())) {
                    stringBuilder.append(player.getName()).append(", ");
                }
            });
            sender.sendMessage(stringBuilder.toString());
        });
    }

    @Command(value = "chat mute <player>")
    @Permission("torosamychat.admin.mute")
    @CommandDescription("禁言玩家")
    public void mutePlayer(CommandSender sender, @Argument("player") Player player) {
        if (TorosamyChatAPI.getToggle(player).toggleMute()) {
            sender.sendMessage(MessageUtil.format(ConfigUtil.langConfig.mute.replace("%target%", player.getName())));
            return;
        }

        sender.sendMessage(MessageUtil.format(ConfigUtil.langConfig.neverMute.replace("%target%", player.getName())));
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
        ItemDisplayHolder.clearInventories();
    }
}
