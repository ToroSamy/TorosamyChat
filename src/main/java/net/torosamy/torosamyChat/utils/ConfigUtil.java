package net.torosamy.torosamyChat.utils;

import net.torosamy.torosamyChat.TorosamyChat;
import net.torosamy.torosamyChat.config.MainConfig;
import net.torosamy.torosamyChat.config.LangConfig;
import net.torosamy.torosamyCore.config.Config;
import net.torosamy.torosamyCore.config.ConfigFile;

import java.util.ArrayList;
import java.util.List;

public class ConfigUtil {
    private static final List<Config> configs = new ArrayList<>();
    
    public static MainConfig mainConfig = new MainConfig();
    public static LangConfig langConfig = new LangConfig();
    
    public static void initConfig() {
        configs.add(new Config(mainConfig, new ConfigFile(TorosamyChat.getInstance(), "config.yml")));
        configs.add(new Config(langConfig, new ConfigFile(TorosamyChat.getInstance(), "lang.yml")));
    }

    public static void reloadConfig() {
        for (Config config : configs) {
            config.load();
        }
    }

    public static void saveConfig() {
        for (Config config : configs) {
            config.save();
        }
    }
}
