package net.torosamy.torosamyChat.commands;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.event.HoverEvent;
import net.torosamy.torosamyChat.api.TorosamyChatAPI;
import net.torosamy.torosamyChat.format.Channel;
import net.torosamy.torosamyChat.item.DisplayGUI;
import net.torosamy.torosamyChat.utils.ConfigUtil;
import net.torosamy.torosamyChat.toggle.Toggle;
import net.torosamy.torosamyCore.menu.MenuHolder;
import net.torosamy.torosamyCore.utils.MessageUtil;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.incendo.cloud.annotation.specifier.Greedy;
import org.incendo.cloud.annotations.Argument;
import org.incendo.cloud.annotations.Command;
import org.incendo.cloud.annotations.CommandDescription;
import org.incendo.cloud.annotations.Permission;
import org.incendo.cloud.annotations.suggestion.Suggestions;
import org.incendo.cloud.context.CommandContext;
import org.incendo.cloud.context.CommandInput;

import java.util.List;

public class PlayerCommands {
    @Command(value = "chat select <channel>")
    @Permission("torosamychat.select")
    @CommandDescription("选择聊天频道")
    public void selectChannel(Player player, @Argument(value = "channel",suggestions = "channel") String channelName) {
        Channel channel = TorosamyChatAPI.getChannel(channelName);
        if (channel == null) {
            player.sendMessage(MessageUtil.component(ConfigUtil.langConfig.notFoundChannel));
            return;
        }

        if (!channel.hasPermission(player)) {
            player.sendMessage(MessageUtil.component(ConfigUtil.langConfig.noPermissionSelectChannel));
            return;
        }

        Toggle toggle = TorosamyChatAPI.getToggle(player);

        Channel oldChannel = TorosamyChatAPI.getChannel(toggle.getChannelName());
        if (oldChannel == null) {
            oldChannel = Channel.DefaultChannel;
        }

        toggle.setChannelName(channelName);

        String message = ConfigUtil.langConfig.selectChannelSuccessfully
                .replace("%old_channel%", oldChannel.getName())
                .replace("%new_channel%", channelName);

        player.sendMessage(MessageUtil.component(message));
    }


    @Command(value = "chat mention toggle")
    @Permission("torosamychat.toggle.mention")
    @CommandDescription("切换提醒状态")
    public void toggleMention(Player player) {
        if (TorosamyChatAPI.getToggle(player).toggleMention()) {
            player.sendMessage(MessageUtil.component(ConfigUtil.langConfig.ignoreMention));
            return;
        }


        player.sendMessage(MessageUtil.component(ConfigUtil.langConfig.neverIgnoreMention));
    }

    @Command(value = "chat silence toggle")
    @Permission("torosamychat.toggle.silence")
    @CommandDescription("切换静默状态")
    public void toggleSilence(Player player) {
        if (TorosamyChatAPI.getToggle(player).toggleSilence()) {
            player.sendMessage(MessageUtil.component(ConfigUtil.langConfig.silence));
            return;
        }

        player.sendMessage(MessageUtil.component(ConfigUtil.langConfig.neverSilence));
    }

    @Command(value = "chat ignore <player>")
    @Permission("torosamychat.ignore")
    @CommandDescription("拉黑玩家")
    public void ignorePlayer(Player sender, @Argument("player") Player player) {
        if (sender.getName().equals(player.getName())) {
            sender.sendMessage(MessageUtil.component(ConfigUtil.langConfig.interactionSelfError));
            return;
        }
        

        if (TorosamyChatAPI.getToggle(sender).toggleIgnorePlayer(player.getName())) {
            sender.sendMessage(MessageUtil.component(ConfigUtil.langConfig.ignore.replace("%target%", player.getName())));
            return;
        }

        sender.sendMessage(MessageUtil.component(ConfigUtil.langConfig.neverIgnore.replace("%target%", player.getName())));
    }

    @Command(value = "chat open <uuid>")
    @Permission("torosamychat.open")
    @CommandDescription("打开容器")
    public void openDisplay(Player player, @Argument("uuid") String uuid) {
        DisplayGUI gui = MenuHolder.getMenu(uuid, DisplayGUI.class);

        if (gui == null) {
            player.sendMessage(MessageUtil.component(ConfigUtil.langConfig.notFoundInv));
            return;
        }
        
        player.openInventory(gui.getInventory());
    }

    @Command(value = "chat color <color>")
    @Permission("torosamychat.color.select")
    @CommandDescription("选择聊天颜色")
    public void selectColor(Player player, @Argument("color") String color) {
        Toggle toggle = TorosamyChatAPI.getToggle(player);
        toggle.setColor(color);
    }

    @Command(value = "chat gradient toggle")
    @Permission("torosamychat.gradient.tic")
    @CommandDescription("切换渐变色状态")
    public void toggleGradient(Player player) {
        if (TorosamyChatAPI.getToggle(player).toggleGradientColors()) {
            player.sendMessage(MessageUtil.component(ConfigUtil.langConfig.gradientColors));
            return;
        }

        player.sendMessage(MessageUtil.component(ConfigUtil.langConfig.neverGradientColors));
    }
    @Command(value = "chat tic toggle")
    @Permission("torosamychat.toggle.tic")
    @CommandDescription("切换口癖状态")
    public void toggleSpeechTic(Player player) {
        if (TorosamyChatAPI.getToggle(player).toggleSpeechTic()) {
            player.sendMessage(MessageUtil.component(ConfigUtil.langConfig.speechTic));
            return;
        }

        player.sendMessage(MessageUtil.component(ConfigUtil.langConfig.neverSpeechTic));
    }
    
    @Command(value = "chat bold toggle")
    @Permission("torosamychat.toggle.bold")
    @CommandDescription("切换粗体状态")
    public void toggleBold(Player player) {
        if (TorosamyChatAPI.getToggle(player).toggleBold()) {
            player.sendMessage(MessageUtil.component(ConfigUtil.langConfig.bold));
            return;
        }
        
        player.sendMessage(MessageUtil.component(ConfigUtil.langConfig.neverBold));
    }

    @Command(value = "chat italic toggle")
    @Permission("torosamychat.toggle.italic")
    @CommandDescription("切换斜体状态")
    public void toggleItalic(Player player) {
        if (TorosamyChatAPI.getToggle(player).toggleItalic()) {
            player.sendMessage(MessageUtil.component(ConfigUtil.langConfig.italic));
            return;
        }
        
        player.sendMessage(MessageUtil.component(ConfigUtil.langConfig.neverItalic));
    }

    @Command(value = "chat strikethrough toggle")
    @Permission("torosamychat.toggle.strikethrough")
    @CommandDescription("切换删除线状态")
    public void toggleStrikethrough(Player player) {
        if (TorosamyChatAPI.getToggle(player).toggleStrikethrough()) {
            player.sendMessage(MessageUtil.component(ConfigUtil.langConfig.strikethrough));
            return;
        }

        player.sendMessage(MessageUtil.component(ConfigUtil.langConfig.neverStrikethrough));
    }

    @Command(value = "chat underline toggle")
    @Permission("torosamychat.toggle.underline")
    @CommandDescription("切换下划线状态")
    public void toggleUnderline(Player player) {
        if (TorosamyChatAPI.getToggle(player).toggleUnderline()) {
            player.sendMessage(MessageUtil.component(ConfigUtil.langConfig.underline));
            return;
        }

        player.sendMessage(MessageUtil.component(ConfigUtil.langConfig.neverUnderline));
    }

    @Command(value = "msg|tell <player> <message>")
    @Permission("torosamychat.tell")
    @CommandDescription("私聊某位玩家")
    public void tellPlayer(Player sender, @Argument("player") Player target,@Greedy @Argument("message") String message) {
        if (sender.getName().equals(target.getName())) {
            sender.sendMessage(MessageUtil.component(ConfigUtil.langConfig.interactionSelfError));
            return;
        }
        
        if (TorosamyChatAPI.getToggle(target).isSilence()) {
            sender.sendMessage(MessageUtil.component(target, ConfigUtil.langConfig.receiverInSilence));
            return;
        }


        if (TorosamyChatAPI.getToggle(sender).isSilence()) {
            sender.sendMessage(MessageUtil.component(sender, ConfigUtil.langConfig.senderInSilence));
            return;
        }
        
        if (!TorosamyChatAPI.canReceiverMessage(sender.getName(), target.getName())) {
            sender.sendMessage(MessageUtil.component(target, ConfigUtil.langConfig.isIgnore));
            return;
        }
        
        if (!target.isOnline()) {
            sender.sendMessage(MessageUtil.component(ConfigUtil.langConfig.playerNotFound));
            return;
        }

        String senderMessage = ConfigUtil.langConfig.tellSender
                .replace("%sender_name%", sender.getName())
                .replace("%receiver_name%", target.getName())
                .replace("%message%", message);

        Component senderComponent = MessageUtil.component(senderMessage)
                .hoverEvent(HoverEvent.showText(MessageUtil.component(ConfigUtil.langConfig.tellSenderHover)))
                .clickEvent(ClickEvent.suggestCommand("/tell " + target.getName() + " "));

        sender.sendMessage(senderComponent);


        String receiverMessage = ConfigUtil.langConfig.tellReceiver
                .replace("%sender_name%", sender.getName())
                .replace("%receiver_name%", target.getName())
                .replace("%message%", message);

        Component receiverComponent = MessageUtil.component(receiverMessage)
                .hoverEvent(HoverEvent.showText(MessageUtil.component(ConfigUtil.langConfig.tellReceiverHover)))
                .clickEvent(ClickEvent.suggestCommand("/tell " + sender.getName() + " "));

        target.sendMessage(receiverComponent);
    }


    @Suggestions("channel")
    public List<String> suggest(CommandContext<CommandSender> context, CommandInput input) {
        return TorosamyChatAPI.getChannelNames();
    }
}
