package net.torosamy.torosamyChat.toggle;

import net.torosamy.torosamyChat.api.TorosamyChatAPI;
import net.torosamy.torosamyChat.format.Channel;
import net.torosamy.torosamyChat.utils.ConfigUtil;
import net.torosamy.torosamyCore.api.TorosamyCoreAPI;
import org.bukkit.Registry;
import org.bukkit.Sound;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;

public class Toggle {
    private String channelName = ConfigUtil.mainConfig.chatFormat.defaultChannel;

    private String color = ConfigUtil.mainConfig.chatFormat.defaultColor;
    
    private boolean bold = false;
    
    private boolean italic = false;
    
    private boolean strikethrough = false;
    
    private boolean underline = false;
    
    private boolean muted = false;
    
    private final List<String> ignoredList = new ArrayList<>();
    
    private boolean isSilence = false;
    
    private boolean ignoreMentioned = false;
    
    private boolean enableSpeechTic = false;
    
    private final List<String> gradientColors = new ArrayList<>();
    
    private boolean gradientColorsEnable = false;
    
    private String speechTicSuffix = ConfigUtil.mainConfig.speechTicSuffix;
    
    private Sound speechTicSound = TorosamyCoreAPI.getSound(ConfigUtil.mainConfig.speechTicSound);
    
    public Toggle() {}
    
    public Toggle(ConfigurationSection config) {
        channelName = config.getString("channelName", ConfigUtil.mainConfig.chatFormat.defaultChannel);
        color = config.getString("color",ConfigUtil.mainConfig.chatFormat.defaultColor);
        bold = config.getBoolean("bold", false);
        italic = config.getBoolean("italic", false);
        strikethrough = config.getBoolean("strikethrough", false);
        underline = config.getBoolean("underline", false);
        muted = config.getBoolean("muted", false);
        isSilence = config.getBoolean("is-silence", false);
        ignoreMentioned = config.getBoolean("ignore-mentioned", false);
        ignoredList.addAll(config.getStringList("ignored-list"));
        enableSpeechTic = config.getBoolean("speech-tic.enable", false);
        speechTicSuffix = config.getString("speech-tic.suffix", ConfigUtil.mainConfig.speechTicSuffix);
        String speechTicSoundName = config.getString("speech-tic.sound", null);
        if (speechTicSoundName != null) {
            speechTicSound = TorosamyCoreAPI.getSound(speechTicSoundName);
        }
        gradientColors.clear();
        gradientColors.addAll(config.getStringList("gradient-colors"));
        gradientColorsEnable = config.getBoolean("gradient-colors-enable", false);
    }

    
    public String getGradientColors() {
        if (gradientColors.isEmpty()) {
            return "";
        }
        return "<gradient:" + String.join(":", gradientColors) + ">";
    }


    public YamlConfiguration getConfig() {
        YamlConfiguration config = new YamlConfiguration();
        config.set("speech-tic.enable", enableSpeechTic);
        config.set("speech-tic.suffix", speechTicSuffix);
        config.set("speech-tic.sound", Registry.SOUNDS.getKey(speechTicSound).getKey());
        config.set("color", color);
        config.set("bold", bold);
        config.set("italic", italic);
        config.set("strikethrough", strikethrough);
        config.set("underline", underline);
        config.set("channelName",channelName);
        config.set("muted", muted);
        config.set("is-silence", isSilence);
        config.set("ignore-mentioned", ignoreMentioned);
        config.set("ignored-list", ignoredList);
        config.set("gradient-colors", gradientColors);
        config.set("gradient-colors-enable", gradientColorsEnable);
        return config;
    }
    
    public boolean ignored(String playerName) {
        for (String it : ignoredList) {
            if (it.equals(playerName)) {
                return true;
            }
        }
        return false;
    }
    public boolean toggleGradientColors() {
        gradientColorsEnable = !gradientColorsEnable;
        return gradientColorsEnable;
    }
    public boolean toggleStrikethrough() {
        strikethrough = !strikethrough;
        return strikethrough;
    }
    public boolean toggleSpeechTic() {
        enableSpeechTic = !enableSpeechTic;
        return enableSpeechTic;
    }
    public boolean toggleUnderline() {
        underline = !underline;
        return underline;
    }
    public boolean toggleBold() {
        bold = !bold;
        return bold;
    }
    public boolean toggleItalic() {
        italic = !italic;
        return italic;
    }
    public boolean toggleMention() {
        ignoreMentioned = !ignoreMentioned;
        return ignoreMentioned;
    }

    public boolean toggleIgnorePlayer(String receiverName) {
        for (String it : ignoredList) {
            if (it.equals(receiverName)) {
                ignoredList.remove(it);
                return false;
            }
        }
        ignoredList.add(receiverName);
        return true;
    }
    public boolean toggleMute() {
        muted = !muted;
        return muted;
    }
    
    
    public boolean toggleSilence() {
        isSilence = !isSilence;
        return isSilence;
    }

    
    public Channel getPlayerChannel(Player player) {
        Channel channel = TorosamyChatAPI.getChannel(channelName);

        if (channel != null && player.hasPermission(channel.getPermission())) {
            return channel;
        }

        channel = TorosamyChatAPI.getChannel(player);
        channelName = channel.getName();
        return channel;
    }

    public boolean isIgnoreMentioned() {
        return ignoreMentioned;
    }
    
    public boolean isGradientColorsEnable() {
        return gradientColorsEnable;
    }
    public boolean isSilence() {
        return isSilence;
    }

    public boolean isMuted() {
        return muted;
    }

    public boolean isUnderline() {
        return underline;
    }

    public boolean isStrikethrough() {
        return strikethrough;
    }

    public boolean isItalic() {
        return italic;
    }

    public boolean isBold() {
        return bold;
    }

    public boolean isEnableSpeechTic() {
        return enableSpeechTic;
    }

    public Sound getSpeechTicSound() {
        return speechTicSound;
    }

    public String getSpeechTicSuffix() {
        return speechTicSuffix;
    }

    public String getColor() {
        return color;
    }

    public String getChannelName() {
        return channelName;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setChannelName(String channelName) {
        this.channelName = channelName;
    }
    
    public void update(Player player) {
        if (!player.hasPermission("torosamychat.toggle.mention")) {
            this.ignoreMentioned = false;
        }

        if (!player.hasPermission("torosamychat.toggle.silence")) {
            this.isSilence = false;
        }
        
        if (!player.hasPermission("torosamychat.color.select")) {
            this.color = ConfigUtil.mainConfig.chatFormat.defaultColor;
        }
        
        if (!player.hasPermission("torosamychat.gradient.tic")) {
            this.gradientColorsEnable = false;
        }
        
        if (!player.hasPermission("torosamychat.toggle.tic")) {
            this.enableSpeechTic = false;
        }

        if (!player.hasPermission("torosamychat.toggle.bold")) {
            this.bold = false;
        }
        
        if (!player.hasPermission("torosamychat.toggle.italic")) {
            this.italic = false;
        }
        if (!player.hasPermission("torosamychat.toggle.underline")) {
            this.underline = false;
        }

        if (!player.hasPermission("torosamychat.toggle.strikethrough")) {
            this.strikethrough = false;
        }
    }
}
