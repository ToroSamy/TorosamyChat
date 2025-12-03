package net.torosamy.torosamyChat.commands;

import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.chat.hover.content.Text;
import net.torosamy.torosamyChat.api.TorosamyChatAPI;
import net.torosamy.torosamyChat.format.Channel;
import net.torosamy.torosamyChat.item.ItemDisplayHolder;
import net.torosamy.torosamyChat.utils.ConfigUtil;
import net.torosamy.torosamyChat.toggle.Toggle;
import net.torosamy.torosamyCore.utils.MessageUtil;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.incendo.cloud.annotation.specifier.Greedy;
import org.incendo.cloud.annotations.Argument;
import org.incendo.cloud.annotations.Command;
import org.incendo.cloud.annotations.CommandDescription;
import org.incendo.cloud.annotations.Permission;

public class PlayerCommands {
    @Command(value = "chat select <channel>", requiredSender = Player.class)
    @Permission("torosamychat.select")
    @CommandDescription("选择聊天频道")
    public void selectChannel(CommandSender sender, @Argument("channel") String channelName) {
        Channel channel = TorosamyChatAPI.getChannel(channelName);
        if (channel == null) {
            sender.sendMessage(MessageUtil.format(ConfigUtil.langConfig.notFoundChannel));
            return;
        }
        
        Player player = (Player) sender;
        if (!player.hasPermission(channel.getPermission())) {
            sender.sendMessage(MessageUtil.format(ConfigUtil.langConfig.noPermissionSelectChannel));
            return;
        }

        Toggle toggle = TorosamyChatAPI.getToggle(player);
        String oldChannelName = TorosamyChatAPI.getChannel(toggle.getChannelName()).getName();
        toggle.setChannelName(channelName);
        player.sendMessage(
                MessageUtil.format(ConfigUtil.langConfig.selectChannelSuccessfully
                    .replace("%old_channel%", oldChannelName)
                    .replace("%new_channel%", channelName)
                )
        );
    }


    @Command(value = "chat mention toggle", requiredSender = Player.class)
    @Permission("torosamychat.toggle.mention")
    @CommandDescription("切换提醒状态")
    public void toggleMention(CommandSender sender) {
        Player player = (Player) sender;
        if (TorosamyChatAPI.getToggle(player).toggleMention()) {
            player.sendMessage(MessageUtil.format(ConfigUtil.langConfig.ignoreMention));
            return;
        }


        player.sendMessage(MessageUtil.format(ConfigUtil.langConfig.neverIgnoreMention));
    }

    @Command(value = "chat silence toggle", requiredSender = Player.class)
    @Permission("torosamychat.toggle.silence")
    @CommandDescription("切换静默状态")
    public void toggleSilence(CommandSender sender) {
        Player player = (Player) sender;
        if (TorosamyChatAPI.getToggle(player).toggleSilence()) {
            player.sendMessage(MessageUtil.format(ConfigUtil.langConfig.silence));
            return;
        }
//        player.addPotionEffect(new PotionEffect(PotionEffectType.WITHER, 200, 1));
        player.sendMessage(MessageUtil.format(ConfigUtil.langConfig.neverSilence));
    }

    @Command(value = "chat ignore <player>")
    @Permission("torosamychat.ignore")
    @CommandDescription("拉黑玩家")
    public void ignorePlayer(Player sender, @Argument("player") Player player) {
        if (sender.getName().equals(player.getName())) {
            sender.sendMessage(MessageUtil.format(ConfigUtil.langConfig.interactionSelfError));
            return;
        }
        

        if (TorosamyChatAPI.getToggle(sender).toggleIgnorePlayer(player.getName())) {
            sender.sendMessage(MessageUtil.format(ConfigUtil.langConfig.ignore).replace("%target%", player.getName()));
            return;
        }

        sender.sendMessage(MessageUtil.format(ConfigUtil.langConfig.neverIgnore.replace("%target%", player.getName())));
    }

    @Command(value = "chat open <uuid>", requiredSender = Player.class)
    @Permission("torosamychat.open")
    @CommandDescription("打开容器")
    public void openDisplay(CommandSender sender, @Argument("uuid") String uuid) {
        Player player = (Player) sender;
        
        Inventory inventory = ItemDisplayHolder.getInventory(uuid);

        if (inventory == null) {
            player.sendMessage(MessageUtil.format(ConfigUtil.langConfig.notFoundInv));
            return;
        }
        
        player.openInventory(inventory);
    }

    @Command(value = "chat color <color>", requiredSender = Player.class)
    @Permission("torosamychat.color.select")
    @CommandDescription("选择聊天颜色")
    public void selectColor(CommandSender sender, @Argument("color") String color) {
        Player player = (Player) sender;
        Toggle toggle = TorosamyChatAPI.getToggle(player);
        toggle.setColor(color);
    }

    @Command(value = "chat gradient toggle", requiredSender = Player.class)
    @Permission("torosamychat.gradient.tic")
    @CommandDescription("切换渐变色状态")
    public void toggleGradient(CommandSender sender) {
        Player player = (Player) sender;
        if (TorosamyChatAPI.getToggle(player).toggleGradientColors()) {
            player.sendMessage(MessageUtil.format(ConfigUtil.langConfig.gradientColors));
            return;
        }

        player.sendMessage(MessageUtil.format(ConfigUtil.langConfig.neverGradientColors));
    }
    @Command(value = "chat tic toggle", requiredSender = Player.class)
    @Permission("torosamychat.toggle.tic")
    @CommandDescription("切换口癖状态")
    public void toggleSpeechTic(CommandSender sender) {
        Player player = (Player) sender;
        if (TorosamyChatAPI.getToggle(player).toggleSpeechTic()) {
            player.sendMessage(MessageUtil.format(ConfigUtil.langConfig.speechTic));
            return;
        }

        player.sendMessage(MessageUtil.format(ConfigUtil.langConfig.neverSpeechTic));
    }
    
    @Command(value = "chat bold toggle", requiredSender = Player.class)
    @Permission("torosamychat.toggle.bold")
    @CommandDescription("切换粗体状态")
    public void toggleBold(CommandSender sender) {
        Player player = (Player) sender;
        if (TorosamyChatAPI.getToggle(player).toggleBold()) {
            player.sendMessage(MessageUtil.format(ConfigUtil.langConfig.bold));
            return;
        }
        
        player.sendMessage(MessageUtil.format(ConfigUtil.langConfig.neverBold));
    }

    @Command(value = "chat italic toggle", requiredSender = Player.class)
    @Permission("torosamychat.toggle.italic")
    @CommandDescription("切换斜体状态")
    public void toggleItalic(CommandSender sender) {
        Player player = (Player) sender;
        if (TorosamyChatAPI.getToggle(player).toggleItalic()) {
            player.sendMessage(MessageUtil.format(ConfigUtil.langConfig.italic));
            return;
        }
        
        player.sendMessage(MessageUtil.format(ConfigUtil.langConfig.neverItalic));
    }

    @Command(value = "chat strikethrough toggle", requiredSender = Player.class)
    @Permission("torosamychat.toggle.strikethrough")
    @CommandDescription("切换删除线状态")
    public void toggleStrikethrough(CommandSender sender) {
        Player player = (Player) sender;
        if (TorosamyChatAPI.getToggle(player).toggleStrikethrough()) {
            player.sendMessage(MessageUtil.format(ConfigUtil.langConfig.strikethrough));
            return;
        }

        player.sendMessage(MessageUtil.format(ConfigUtil.langConfig.neverStrikethrough));
    }

    @Command(value = "chat underline toggle", requiredSender = Player.class)
    @Permission("torosamychat.toggle.underline")
    @CommandDescription("切换下划线状态")
    public void toggleUnderline(CommandSender sender) {
        Player player = (Player) sender;
        if (TorosamyChatAPI.getToggle(player).toggleUnderline()) {
            player.sendMessage(MessageUtil.format(ConfigUtil.langConfig.underline));
            return;
        }

        player.sendMessage(MessageUtil.format(ConfigUtil.langConfig.neverUnderline));
    }

    @Command(value = "msg|tell <player> <message>")
    @Permission("torosamychat.tell")
    @CommandDescription("私聊某位玩家")
    public void tellPlayer(Player sender, @Argument("player") Player target,@Greedy @Argument("message") String message) {
        if (sender.getName().equals(target.getName())) {
            sender.sendMessage(MessageUtil.format(ConfigUtil.langConfig.interactionSelfError));
            return;
        }
        
        if (TorosamyChatAPI.getToggle(target).isSilence()) {
            sender.sendMessage(MessageUtil.format(target, ConfigUtil.langConfig.receiverInSilence));
            return;
        }

        Player player = (Player) sender;
        
        if (TorosamyChatAPI.getToggle(sender).isSilence()) {
            player.sendMessage(MessageUtil.format(player, ConfigUtil.langConfig.senderInSilence));
            return;
        }
        
        if (!TorosamyChatAPI.canReceiverMessage(player.getName(), target.getName())) {
            player.sendMessage(MessageUtil.format(target, ConfigUtil.langConfig.isIgnore));
            return;
        }
        
        if (!target.isOnline()) {
            sender.sendMessage(MessageUtil.format(ConfigUtil.langConfig.playerNotFound));
            return;
        }

        TextComponent senderMessage = new TextComponent(MessageUtil.format(ConfigUtil.langConfig.tellSender
                .replaceAll("%sender_name%", sender.getName())
                .replaceAll("%receiver_name%", target.getName())
                .replaceAll("%message%", message)
        ));
        
        senderMessage.setHoverEvent(new HoverEvent(
                HoverEvent.Action.SHOW_TEXT, 
                new Text(MessageUtil.format(ConfigUtil.langConfig.tellSenderHover))
        ));
        
        senderMessage.setClickEvent(new ClickEvent(
                ClickEvent.Action.SUGGEST_COMMAND, 
                "/tell " + target.getName() + " "
        ));
        sender.sendMessage(senderMessage);


        TextComponent receiverMessage = new TextComponent(MessageUtil.format(ConfigUtil.langConfig.tellReceiver
                .replaceAll("%sender_name%", sender.getName())
                .replaceAll("%receiver_name%", target.getName())
                .replaceAll("%message%", message)
        ));

        receiverMessage.setHoverEvent(new HoverEvent(
                HoverEvent.Action.SHOW_TEXT,
                new Text(MessageUtil.format(ConfigUtil.langConfig.tellReceiverHover))
        ));

        receiverMessage.setClickEvent(new ClickEvent(
                ClickEvent.Action.SUGGEST_COMMAND,
                "/tell " + sender.getName() + " "
        ));
        target.sendMessage(receiverMessage);
    }
}
