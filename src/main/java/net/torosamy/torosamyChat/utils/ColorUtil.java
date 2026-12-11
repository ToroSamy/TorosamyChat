package net.torosamy.torosamyChat.utils;

import net.kyori.adventure.text.minimessage.MiniMessage;
import net.torosamy.torosamyChat.toggle.Toggle;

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
        if (originalMessage == null || originalMessage.isEmpty()) {
            return "";
        }

        String noLegacyColors = originalMessage.replaceAll("(?i)&[0-9a-fk-or]", "");

        return MiniMessage.miniMessage().stripTags(noLegacyColors);
    }
}
