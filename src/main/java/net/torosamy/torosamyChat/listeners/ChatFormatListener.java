package net.torosamy.torosamyChat.listeners;

import com.google.gson.JsonObject;
import io.papermc.paper.event.player.AsyncChatEvent;
import me.clip.placeholderapi.PlaceholderAPI;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import net.torosamy.torosamyChat.TorosamyChat;
import net.torosamy.torosamyChat.api.TorosamyChatAPI;
import net.torosamy.torosamyChat.format.Channel;
import net.torosamy.torosamyChat.toggle.Toggle;
import net.torosamy.torosamyChat.utils.ConfigUtil;
import net.torosamy.torosamyCore.utils.MessageUtil;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;

import java.nio.charset.StandardCharsets;
import java.util.List;

public class ChatFormatListener implements Listener {
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void onChat(AsyncChatEvent event) {
        Player player = event.getPlayer();

        Toggle toggle = TorosamyChatAPI.getToggle(player);

        if (toggle.isMuted()) {
            event.setCancelled(true);
            player.sendMessage(MessageUtil.component(ConfigUtil.langConfig.muteWarning));
            return;
        }

        String originalMessage = PlainTextComponentSerializer.plainText().serialize(event.message());

        Channel channel = toggle.getPlayerChannel(player);
        Component component = channel.getTextComponent(player, originalMessage);

        if (toggle.isSilence()) {
            player.sendMessage(component);
            Bukkit.getConsoleSender().sendMessage(component);
            event.viewers().clear();
            event.setCancelled(true);
            return;
        }

        List<Player> receivers = channel.getReceiverList();

        for (Player it : receivers) {
            if (!TorosamyChatAPI.canReceiverMessage(player.getName(), it.getName())) {
                continue;
            }
            it.sendMessage(component);
        }

        // 调度回主线程：音效、控制台输出、Bungee 转发
        Bukkit.getScheduler().runTask(TorosamyChat.getInstance(), () -> {
            playSpeechTicSound(player, toggle, receivers);
            Bukkit.getConsoleSender().sendMessage(component);
            bungee(player, originalMessage);
        });

        event.viewers().clear();
        event.setCancelled(true);
    }

    private void playSpeechTicSound(Player sender, Toggle toggle, List<Player> receivers) {
        if (!toggle.isEnableSpeechTic()) {
            return;
        }

        Sound sound = toggle.getSpeechTicSound();
        float volume = (float) ConfigUtil.mainConfig.speechTicSoundVolume;
        float pitch = (float) ConfigUtil.mainConfig.speechTicSoundPitch;
        double distance = ConfigUtil.mainConfig.speechTicDistance;

        sender.playSound(sender.getLocation(), sound, volume, pitch);

        for (Player receiver : receivers) {
            if (canHearTicSound(sender, receiver, distance)) {
                receiver.playSound(receiver.getLocation(), sound, volume, pitch);
            }
        }
    }


    private boolean canHearTicSound(Player sender, Player receiver, double distance) {
        if (distance <= 0) {
            return true;
        }

        if (!receiver.getWorld().getName().equals(sender.getWorld().getName())) {
            return false;
        }

        return receiver.getLocation().distance(sender.getLocation()) < distance;
    }

    private void bungee(Player player, String originalMessage) {
        if (!ConfigUtil.mainConfig.bungee.enabled) {
            return;
        }

        if (!ConfigUtil.mainConfig.bungee.forwardOp && player.isOp()) {
            return;
        }

        JsonObject root = new JsonObject();
        root.addProperty("plugin", TorosamyChat.getInstance().getName() + ":" + ConfigUtil.mainConfig.bungee.eventName);

        String message = ConfigUtil.mainConfig.bungee.format
                .replace("%message%", originalMessage);

        JsonObject params = new JsonObject();
        params.addProperty("message", PlaceholderAPI.setPlaceholders(player, message));

        root.add("params", params);

        byte[] payload = root.toString().getBytes(StandardCharsets.UTF_8);
        player.sendPluginMessage(TorosamyChat.getInstance(), ConfigUtil.mainConfig.bungee.channel, payload);
    }
}