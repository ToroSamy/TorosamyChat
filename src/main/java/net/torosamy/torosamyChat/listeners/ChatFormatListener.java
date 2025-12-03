package net.torosamy.torosamyChat.listeners;

import net.kyori.adventure.text.Component;
import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.chat.BaseComponent;
import net.torosamy.torosamyChat.api.TorosamyChatAPI;
import net.torosamy.torosamyChat.format.Channel;
import net.torosamy.torosamyChat.toggle.Toggle;
import net.torosamy.torosamyChat.utils.ConfigUtil;
import net.torosamy.torosamyCore.api.TorosamyCoreAPI;
import net.torosamy.torosamyCore.utils.MessageUtil;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;

import java.util.List;

public class ChatFormatListener implements Listener {
    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onChat(AsyncPlayerChatEvent event) {
        if (event.isCancelled()) {
            return;
        }
        
        if (event.getMessage().startsWith("/")) {
            return;
        }

        Player player = event.getPlayer();

        Toggle toggle = TorosamyChatAPI.getToggle(player);

        if (toggle.isMuted()) {
            event.setCancelled(true);
            player.sendMessage(MessageUtil.format(ConfigUtil.langConfig.muteWarning));
            return;
        }
        
        String originalMessage = event.getMessage();
        
        Channel channel = toggle.getPlayerChannel(player);

        Component component = channel.getTextComponent(player, originalMessage);
        
        if (toggle.isSilence()) {
            player.sendMessage(component);
            Bukkit.getConsoleSender().sendMessage(component);
            event.getRecipients().clear();
            return;
        }

        Sound ticSound = toggle.getSpeechTicSound();
        float volume = (float) ConfigUtil.mainConfig.speechTicSoundVolume;
        float pitch = (float) ConfigUtil.mainConfig.speechTicSoundPitch;

        if (toggle.isEnableSpeechTic()) {
            player.playSound(player.getLocation(), ticSound,volume,pitch);
        }
        
        List<Player> players = channel.getReceiverList();

        for (Player it : players) {
            if (!TorosamyChatAPI.canReceiverMessage(player.getName(), it.getName())) {
                continue;
            }

            it.sendMessage(component);

            if (!toggle.isEnableSpeechTic()) {
                continue;
            }
            
            if (ConfigUtil.mainConfig.speechTicDistance <= 0) {
                it.playSound(it.getLocation(), ticSound,volume,pitch);
                continue;
            }
            
            
            if (it.getWorld().getName().equals(player.getWorld().getName()) &&
                it.getLocation().distance(player.getLocation()) < ConfigUtil.mainConfig.speechTicDistance) {
                it.playSound(it.getLocation(), ticSound,volume,pitch);
            }
        }

        Bukkit.getConsoleSender().sendMessage(component);

        event.getRecipients().clear();
        event.setCancelled(true);
    }
}
