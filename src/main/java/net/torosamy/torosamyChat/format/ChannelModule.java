package net.torosamy.torosamyChat.format;

import net.kyori.adventure.text.Component;

import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.event.HoverEvent;
import net.torosamy.torosamyChat.api.TorosamyChatAPI;
import net.torosamy.torosamyChat.item.ItemDisplayHolder;
import net.torosamy.torosamyChat.toggle.Toggle;
import net.torosamy.torosamyChat.utils.ColorUtil;
import net.torosamy.torosamyChat.utils.ConfigUtil;
import net.torosamy.torosamyChat.utils.MentionUtil;
import net.torosamy.torosamyCore.api.TorosamyCoreAPI;
import net.torosamy.torosamyCore.utils.MessageUtil;
import org.bukkit.Sound;
import org.bukkit.configuration.ConfigurationSection;
import java.util.UUID;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;

public class ChannelModule {
    private String name;
    
    private String text;
    
    private String permission;
    
    private String command;
    
    private List<String> hover = new ArrayList<>();
    
    public ChannelModule(ConfigurationSection yml, String name) {
        this.name = name;
        this.text = yml.getString("text", "");
        this.permission = yml.getString("permission", "anyone");
        this.command = yml.getString("command", "");
        this.hover.addAll(yml.getStringList("hover"));
    }
    
    private Component getItemDisplayHolderComponent(Player player, String originalMessage) {
        String message = ColorUtil.removeColor(originalMessage);
        
        if (ConfigUtil.mainConfig.display.item.enabled &&
            player.hasPermission(ConfigUtil.mainConfig.display.item.permission) &&
            message.equals(ConfigUtil.mainConfig.display.item.key)) {

            String updatedMessage = ConfigUtil.mainConfig.display.item.format.replace(
                    "%item%",
                    TorosamyCoreAPI.getDisplayName(player.getEquipment().getItemInMainHand())
            );


            UUID uuid = ItemDisplayHolder.createItemDisplay(player);
            
            return getItemDisplayHolderComponent(player, uuid, updatedMessage);
        }

        if (ConfigUtil.mainConfig.display.inventory.enabled &&
            player.hasPermission(ConfigUtil.mainConfig.display.inventory.permission) &&
            message.equals(ConfigUtil.mainConfig.display.inventory.key)) {

            String updatedMessage = ConfigUtil.mainConfig.display.inventory.format;

            UUID uuid = ItemDisplayHolder.createPlayerInventoryDisplay(player);

            return getItemDisplayHolderComponent(player, uuid, updatedMessage);
        }

        if (ConfigUtil.mainConfig.display.enderchest.enabled &&
            player.hasPermission(ConfigUtil.mainConfig.display.enderchest.permission) &&
            message.equals(ConfigUtil.mainConfig.display.enderchest.key)) {

            String updatedMessage = ConfigUtil.mainConfig.display.enderchest.format;

            UUID uuid = ItemDisplayHolder.createEnderChestDisplay(player);

            return getItemDisplayHolderComponent(player, uuid, updatedMessage);
        }
        return null;
    }

    private Component getItemDisplayHolderComponent(Player player, UUID uuid, String updatedMessage) {
        Component hover = MessageUtil.component(player, ConfigUtil.langConfig.clickToLook);
        
        String command = "/chat open " + uuid;

        return MessageUtil.deserialize(player, updatedMessage)
                .hoverEvent(HoverEvent.showText(hover))
                .clickEvent(ClickEvent.runCommand(command));
    }
    
    public Component getTextComponent(Player player, String originalMessage) {
        if (!"anyone".equals(permission) && !player.hasPermission(permission)) {
            return null;
        }

        if (text.contains("%message%")) {
            Component component = getItemDisplayHolderComponent(player, originalMessage);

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

        Component textComponent = MessageUtil.component(player, text.replaceAll("%message%", Matcher.quoteReplacement(originalMessage)));
        
        
        if (!hover.isEmpty()) {
            Component hover = MessageUtil.component(player, String.join("\n", this.hover));

            textComponent = textComponent.hoverEvent(HoverEvent.showText(hover));
        }
        
        if (!command.isEmpty()) {
            textComponent = textComponent.clickEvent(ClickEvent.suggestCommand(
                    MessageUtil.format(player, command)
            ));
        }

        return textComponent;
    }
}
