package net.torosamy.torosamyChat.utils;

import net.torosamy.torosamyChat.api.TorosamyChatAPI;
import net.torosamy.torosamyChat.toggle.Toggle;
import net.torosamy.torosamyCore.utils.MessageUtil;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class MentionUtil {

    public static String mention(String message, Player sender) {
        String mentionEveryone = mentionEveryone(message, sender);
        
        if (mentionEveryone != null) {
            message = mentionEveryone;
        }
        
        if (!sender.hasPermission(ConfigUtil.mainConfig.mention.player.permission)) {
            return message;
        }
        
        List<Player> targets = getMentionTargets(message);
        if (targets.isEmpty()) {
            return message;
        }
        
        String newMessage = message;

        Toggle toggle = TorosamyChatAPI.getToggle(sender);

        String color = ColorUtil.getColor(toggle);

        String format = ConfigUtil.mainConfig.mention.player.format;
        
        for (Player target : targets) {
            if (!TorosamyChatAPI.canMention(sender, target)) {
                continue;
            }
            
            newMessage = newMessage.replaceAll(
                    ConfigUtil.mainConfig.mention.player.target + target.getName(),
                    "&r"+format + color
            ).replace("%target%", target.getName());

            mentionPlayer(sender, target);
        }
        
        
        return newMessage;
    }

    private static String mentionEveryone(String message, Player player) {
        String targetLabel = ConfigUtil.mainConfig.mention.everyone.target;

        if (targetLabel == null || targetLabel.isEmpty()) {
            return null;
        }

        if (!message.contains(targetLabel)) {
            return null;
        }
        
        String permission = ConfigUtil.mainConfig.mention.everyone.permission;
        if (permission == null || permission.isEmpty() || !player.hasPermission(permission)) {
            return null;
        }
        
        for (Player target : Bukkit.getOnlinePlayers()) {
            if (!TorosamyChatAPI.canMention(player, target)) {
                continue;
            }
            mentionPlayer(player, target);
        }
        Toggle toggle = TorosamyChatAPI.getToggle(player);
        
        String color = ColorUtil.getColor(toggle);
        
        String format = ConfigUtil.mainConfig.mention.everyone.format;

        return message.replaceAll(
                Pattern.quote(ConfigUtil.mainConfig.mention.everyone.target),
                "&r"+format + color);
    }


    
    private static void mentionPlayer(Player sender, Player player) {
        player.playSound(player.getLocation(),Sound.ENTITY_PLAYER_LEVELUP,1,1);

        player.sendTitle(
                MessageUtil.format(sender, ConfigUtil.langConfig.mentionBigTitle), 
                MessageUtil.format(sender, ConfigUtil.langConfig.mentionSmallTitle)
        );
    }

    private static List<Player> getMentionTargets(String message) {
        List<Player> result = new ArrayList<>();
        for (Player onlinePlayer : Bukkit.getOnlinePlayers()) {
            if (!message.contains(ConfigUtil.mainConfig.mention.player.target + onlinePlayer.getName())) {
                continue;
            }
            result.add(onlinePlayer);
        }
        return result;
    }
}
