package net.torosamy.torosamyChat.api;

import net.torosamy.torosamyChat.TorosamyChat;
import net.torosamy.torosamyChat.format.Channel;
import net.torosamy.torosamyChat.item.DisplayGUI;
import net.torosamy.torosamyChat.toggle.Toggle;
import net.torosamy.torosamyChat.utils.ConfigUtil;
import net.torosamy.torosamyCore.api.TorosamyCoreAPI;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class TorosamyChatAPI {
    private final static ConcurrentHashMap<String, Toggle> playerToggles = new ConcurrentHashMap<>();

    private final static List<Channel> channels = new ArrayList<>();
    
    private static Channel defaultChannel;

    public static Toggle getToggle(Player player) {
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
        Toggle senderToggle = playerToggles.get(senderName);
        Toggle receiverToggle = playerToggles.get(receiverName);


        if (senderToggle.isSilence() || receiverToggle.isSilence()) {
            return false;
        }
        
        if (senderToggle.ignored(receiverName)) {
            return false;
        }
        

        if (receiverToggle.ignored(senderName)) {
            return false;
        }


        return true;
    }


    public static void reloadToggles() {
        playerToggles.clear();
        TorosamyCoreAPI.getConfigs(TorosamyChat.instance, List.of("Toggle")).forEach((playerName, config)-> {
            Toggle toggle = new Toggle(config);
            playerToggles.put(playerName, toggle);
        });
    }

    public static void saveToggles() {
        File toggleFolder = new File(TorosamyChat.instance.getDataFolder(), "Toggle");

        if (!toggleFolder.exists()) {
            toggleFolder.mkdirs();
        }

        playerToggles.forEach((playerName, toggle) -> {
            String fileName = playerName + ".yml";
            File file = new File(toggleFolder, fileName);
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

        Map<String, ConfigurationSection> configs = TorosamyCoreAPI.getConfigs(TorosamyChat.instance, List.of("Channels"));

        if (configs.isEmpty()) {
            TorosamyChat.instance.saveResource("Channels" + File.separator + "player.yml", false);
            TorosamyChat.instance.saveResource("Channels" + File.separator + "admin.yml", false);
            configs.putAll(TorosamyCoreAPI.getConfigs(TorosamyChat.instance, List.of("Channels")));
        }
        
//        if (TorosamyChat.marryPluginEnabled) {
//            for (Marry marry : MarryAPI.getMarries()) {
//                ConfigurationSection section = marry.getChannelConfig();
//                if (section == null) {
//                    continue;
//                }
//                yamls.put(marry.getUuid(), section);
//            }
//        }

        configs.entrySet().stream().filter(pair->
                pair.getValue().getBoolean("setting.enabled", false)
        ).forEach(pair-> {
            Channel channel = new Channel(pair.getValue(), pair.getKey());
            if (channel.getName().equals(ConfigUtil.mainConfig.chatFormat.defaultChannel)) {
                defaultChannel = channel;
            }
            channels.add(channel);
        });
    }


    public static Channel getChannel(Player player) {
        Channel channel = getDefaultChannel();

        for (Channel it : channels) {
            if (!player.hasPermission(it.getPermission())) {
                continue;
            }

            if (it.getPriority() < channel.getPriority()) {
                channel = it;
            }
        }

        return channel;
    }


    public static Channel getChannel(String channelName) {
        for (Channel it : channels) {
            if (it.getName().equals(channelName)) return it;
        }
        return null;
    }


    public static List<Channel> getChannels() {
        return channels;
    }

    public static Channel getDefaultChannel() {
        return defaultChannel;
    }
}
