package net.torosamy.torosamyChat.utils;

import net.torosamy.torosamyChat.toggle.Toggle;
import org.bukkit.ChatColor;

public class ColorUtil {
    public static String getColor(Toggle toggle) {
        String color = toggle.isGradientColorsEnable() ?
                toggle.getGradientColors() :
                toggle.getColor();
        
        StringBuilder stringBuilder = new StringBuilder(color);
        
        if (toggle.isBold()) {
            stringBuilder.append("&l");
        }
        if (toggle.isItalic()) {
            stringBuilder.append("&o");
        }
        if (toggle.isUnderline()) {
            stringBuilder.append("&n");
        }
        if (toggle.isStrikethrough()) {
            stringBuilder.append("&m");
        }
        return stringBuilder.toString();
    }
    public static String removeColor(String originalMessage) {
        String cleanedMessage = ChatColor.translateAlternateColorCodes('&', originalMessage);
        
        return ChatColor.stripColor(cleanedMessage);
    }
}
