package net.torosamy.torosamyChat.api;

import net.torosamy.torosamyChat.TorosamyChat;
import net.torosamy.torosamyChat.format.Channel;
import net.torosamy.torosamyChat.toggle.Toggle;
import net.torosamy.torosamyChat.utils.ConfigUtil;
import net.torosamy.torosamyCore.api.TorosamyCoreAPI;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

public class TorosamyChatAPI {
    private final static ConcurrentHashMap<String, Toggle> playerToggles = new ConcurrentHashMap<>();

    private final static List<Channel> channels = new ArrayList<>();

    public static @NonNull Toggle getToggle(Player player) {
        Toggle toggle = playerToggles.computeIfAbsent(player.getName(), name -> new Toggle());
        
        toggle.update(player);
        
        return toggle;
    }
    
    public static boolean canMention(Player sender, Player receiver) {
        if (sender.hasPermission(ConfigUtil.mainConfig.mention.forceMentionPermission)) {
            return true;
        }

        if (!canReceiverMessage(sender.getName(), receiver.getName())) {
            return false;
        }

        Toggle senderToggle = getToggle(sender);
        Toggle receiverToggle = getToggle(receiver);

        return !senderToggle.isIgnoreMentioned() && !receiverToggle.isIgnoreMentioned();
    }
    
    
    public static boolean canReceiverMessage(String senderName, String receiverName) {
        Toggle senderToggle = playerToggles.computeIfAbsent(senderName, it->new Toggle());
        Toggle receiverToggle = playerToggles.computeIfAbsent(receiverName, it->new Toggle());


        if (senderToggle.isSilence() || receiverToggle.isSilence()) {
            return false;
        }
        
        if (senderToggle.ignored(receiverName)) {
            return false;
        }

        return !receiverToggle.ignored(senderName);
    }


    public static void reloadToggles() {
        playerToggles.clear();
        TorosamyCoreAPI.getConfigs(TorosamyChat.getInstance(), List.of("Toggle")).forEach((playerName, config)-> {
            Toggle toggle = new Toggle(config, config.getString("channelName", Channel.DefaultChannel.getName()));
            playerToggles.put(playerName, toggle);
        });
    }

    public static void saveToggles() {
        File toggleFolder = new File(TorosamyChat.getInstance().getDataFolder(), "Toggle");

        if (!toggleFolder.exists() && !toggleFolder.mkdirs()) {
            return;
        }

        playerToggles.forEach((playerName, toggle) -> {
            File file = new File(toggleFolder, playerName + ".yml");
            YamlConfiguration config = toggle.getConfig();
            try {
                config.save(file);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });
    }

    public static void putToggle(String playerName) {
        if (playerToggles.containsKey(playerName)) {
            return;
        }
        playerToggles.put(playerName, new Toggle());
    }


    public static void reloadChannels() {
        channels.clear();

        TorosamyCoreAPI.getConfigs(TorosamyChat.getInstance(), List.of("Channels")).forEach((name, config) -> {
            if (!config.getBoolean("setting.enabled", true)) {
                return;
            }

            Channel channel = new Channel(config, name);
            channels.add(channel);
        });
    }


    public static @NonNull Channel getChannel(Player player) {
        Channel channel = Channel.DefaultChannel;

        for (Channel it : channels) {
            if (!it.hasPermission(player)) {
                continue;
            }

            if (it.getPriority() < channel.getPriority()) {
                channel = it;
            }
        }

        return channel;
    }


    public static @Nullable Channel getChannel(@NonNull String channelName) {
        for (Channel it : channels) {
            if (it.getName().equals(channelName)) return it;
        }
        return null;
    }

    public static List<String> getChannelNames() {
        return channels.stream().map(Channel::getName).toList();
    }
}
