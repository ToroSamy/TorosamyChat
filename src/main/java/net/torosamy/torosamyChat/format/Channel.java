package net.torosamy.torosamyChat.format;

import net.kyori.adventure.text.Component;
import net.md_5.bungee.api.chat.*;

import net.torosamy.torosamyChat.api.TorosamyChatAPI;
import net.torosamy.torosamyCore.utils.MessageUtil;
import org.bukkit.Bukkit;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.jspecify.annotations.NonNull;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Channel {
    public static final Channel DefaultChannel = new Channel();

    private final List<String> enableWorld = new ArrayList<>();
    
    private final List<ChannelModule> modules = new ArrayList<>();
    
    private final String permission;
    
    private final int priority;
    
    private final String name;
    
    private final String whoCanReceive;

    private Channel() {
        modules.add(ChannelModule.DefaultModule);
        permission = "anyone";
        priority = 114514;
        name = UUID.randomUUID().toString();
        whoCanReceive = "All";
    }
    
    public Channel(ConfigurationSection yml, String name) {
        this.name = name.replace(".yml","").replace(".yaml","");
        permission = yml.getString("setting.permission", "anyone");
        priority = yml.getInt("setting.priority", 100);
        enableWorld.addAll(yml.getStringList("setting.enabled-world"));
        whoCanReceive = yml.getString("setting.who-can-receive", "All");

        ConfigurationSection moduleSection = yml.getConfigurationSection("module");

        if (moduleSection != null) {
            for (String moduleName : moduleSection.getKeys(false)) {
                ConfigurationSection config = moduleSection.getConfigurationSection(moduleName);
                
                if (config == null) {
                    continue;
                }
                modules.add(new ChannelModule(config, moduleName));                
            }
        }

    }

    public Component getTextComponent(Player player, String originalMessage) {
        List<Component> components = new ArrayList<>();
        
        for (ChannelModule module : modules) {
            Component component = module.getTextComponent(player, originalMessage);
            if (component == null) {
                continue;
            }
            components.add(component);
        }


        return MessageUtil.component(components);
    }
    private List<Player> getPlayersInSameChannel() {
        List<Player> players = new ArrayList<>();
        for (Player player : Bukkit.getOnlinePlayers()) {
            if (TorosamyChatAPI.getToggle(player).getChannelName().equals(name)) {
                players.add(player);
            }
        }
        return players;
    }
    private List<Player> getPlayersInEnabledWorld() {
        List<Player> players = new ArrayList<>();

        for (Player onlinePlayer : Bukkit.getOnlinePlayers()) {
            if (!enableWorld.contains(onlinePlayer.getWorld().getName())) {
                continue;
            }
            
            players.add(onlinePlayer);
        }
        return players;
    }
    public List<Player> getReceiverList() {
        if ("World".equals(whoCanReceive)) {
            return getPlayersInEnabledWorld();
        }

        if ("Channel".equals(whoCanReceive)) {
            return getPlayersInSameChannel();
        }

        return new ArrayList<>(Bukkit.getOnlinePlayers());
    }

    public boolean hasPermission(Player player) {
        if ("anyone".equals(permission)) {
            return true;
        }
        return player.hasPermission(permission);
    }

    public int getPriority() {
        return priority;
    }

    public String getName() {
        return name;
    }

    public @NonNull Channel priority(@NonNull Channel channel) {
        if (channel.priority < this.priority) {
            return channel;
        }

        return this;
    }
}
