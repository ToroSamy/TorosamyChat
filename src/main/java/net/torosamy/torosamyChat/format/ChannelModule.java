package net.torosamy.torosamyChat.format;

import me.clip.placeholderapi.PlaceholderAPI;
import net.kyori.adventure.text.Component;

import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.event.HoverEvent;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.torosamy.torosamyChat.api.TorosamyChatAPI;
import net.torosamy.torosamyChat.item.DisplayEnderChestGUI;
import net.torosamy.torosamyChat.item.DisplayInventoryGUI;
import net.torosamy.torosamyChat.item.DisplayItemGUI;
import net.torosamy.torosamyChat.toggle.Toggle;
import net.torosamy.torosamyChat.utils.ColorUtil;
import net.torosamy.torosamyChat.utils.ConfigUtil;
import net.torosamy.torosamyChat.utils.MentionUtil;
import net.torosamy.torosamyCore.api.TorosamyCoreAPI;
import net.torosamy.torosamyCore.utils.MessageUtil;
import org.bukkit.configuration.ConfigurationSection;
import java.util.UUID;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;

public class ChannelModule {
    public static final ChannelModule DefaultModule = new ChannelModule();

    private final String name;
    
    private final String text;
    
    private final String permission;
    
    private final String command;
    
    private final List<String> hover = new ArrayList<>();

    private ChannelModule() {
        this.name = "player";
        this.text = "&f%player_name%: %message%";
        this.permission = "anyone";
        this.command = "";
    }

    public ChannelModule(ConfigurationSection yml, String name) {
        this.name = name;
        this.text = yml.getString("text", "");
        this.permission = yml.getString("permission", "anyone");
        this.command = yml.getString("command", "");
        this.hover.addAll(yml.getStringList("hover"));
    }

    public Component getTextComponent(Player player, String originalMessage) {
        if (!"anyone".equals(permission) && !player.hasPermission(permission)) {
            return null;
        }

        if (text.contains("%message%")) {
            Component component = getDisplayGUI(player, originalMessage);
            if (component != null) {
                return component;
            }
            
            if (!player.hasPermission(ConfigUtil.mainConfig.chatFormat.useColorPermission)) {
                originalMessage = ColorUtil.removeColor(originalMessage);
            }

            originalMessage = ColorUtil.getColor(TorosamyChatAPI.getToggle(player)) + originalMessage;
            
            originalMessage = MentionUtil.mention(originalMessage, player);
        }
        Toggle toggle = TorosamyChatAPI.getToggle(player);

        if (toggle.isEnableSpeechTic()) {
            originalMessage += toggle.getSpeechTicSuffix();
        }

        Component textComponent = MessageUtil.component(player, text.replace("%message%", Matcher.quoteReplacement(originalMessage)));
        
        
        if (!hover.isEmpty()) {
            Component hover = MessageUtil.component(player, String.join("\n", this.hover));

            textComponent = textComponent.hoverEvent(HoverEvent.showText(hover));
        }
        
        if (!command.isEmpty()) {
            textComponent = textComponent
                    .clickEvent(ClickEvent.suggestCommand(PlaceholderAPI.setPlaceholders(player, command)));
        }

        return textComponent;
    }

    private Component getDisplayGUI(Player player, String originalMessage) {
        String message = ColorUtil.removeColor(originalMessage);

        if (message.equals(ConfigUtil.mainConfig.display.enderchest.key)) {
            return DisplayEnderChestGUI.generate(player);
        }

        if (message.equals(ConfigUtil.mainConfig.display.inventory.key)) {
            return DisplayInventoryGUI.generate(player);
        }

        if (message.equals(ConfigUtil.mainConfig.display.item.key)) {
            return DisplayItemGUI.generate(player);
        }

        return null;
    }

    public String getName() {
        return name;
    }
}
