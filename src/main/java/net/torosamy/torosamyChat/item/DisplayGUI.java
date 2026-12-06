package net.torosamy.torosamyChat.item;


import net.torosamy.torosamyChat.TorosamyChat;
import net.torosamy.torosamyChat.utils.ConfigUtil;
import net.torosamy.torosamyCore.menu.MenuHolder;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.UUID;


public abstract class DisplayGUI extends MenuHolder {
    private final Player player;

    public DisplayGUI(Player player, int size) {
        super(UUID.randomUUID().toString(), ConfigUtil.langConfig.inventoryTitle, size, false);
        this.player = player;
    }

    public Player getOwner() {
        return player;
    }

}
