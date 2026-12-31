package net.torosamy.torosamyChat.config;

import net.torosamy.torosamyCore.config.IConfigManage;

public class MainConfig implements IConfigManage {
    public ChatFormat chatFormat = new ChatFormat();
    public class ChatFormat implements IConfigManage {
        public String defaultColor;
        public String useColorPermission;
    }
    
    public String speechTicSuffix;
    public String speechTicSound;
    public double speechTicSoundVolume;
    public double speechTicSoundPitch;
    public Integer speechTicDistance;
    
    public Mention mention = new Mention();
    public class Mention implements IConfigManage {
        public String forceMentionPermission;
        public MentionOption player = new MentionOption();
        public MentionOption everyone = new MentionOption();
        public class MentionOption implements IConfigManage {
            public String permission;
            public String target;
            public String format;
        }
    }
    
    public Display display = new Display();
    public class Display implements IConfigManage {
        public DisplayOption item = new DisplayOption();
        public DisplayOption inventory = new DisplayOption();
        public DisplayOption enderchest = new DisplayOption();
        
        public class DisplayOption implements IConfigManage {
            public Boolean enabled;
            public String permission;
            public String key;
            public String format;
            public Integer autoCancelSecond = 90;
        }
    }

    public Bungee bungee = new Bungee();
    public class Bungee implements IConfigManage {
        public boolean enabled;
        public boolean forwardOp;
        public String format;
        public String eventName;
        public String host = "127.0.0.1";
        public Integer port = 25566;
        public String token = "";
        public Integer reconnectInterval = 3000;
    }
}
