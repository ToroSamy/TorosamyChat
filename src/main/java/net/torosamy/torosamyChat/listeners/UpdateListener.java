package net.torosamy.torosamyChat.listeners;

import net.torosamy.torosamyChat.api.TorosamyChatAPI;
import net.torosamy.torosamyChat.item.DisplayEnderChestGUI;
import net.torosamy.torosamyChat.item.DisplayInventoryGUI;
import net.torosamy.torosamyChat.item.DisplayItemGUI;
import net.torosamy.torosamyCore.menu.MenuHolder;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public class UpdateListener implements Listener {
    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();
        
        TorosamyChatAPI.putToggle(player.getName());
    }
    
//    @EventHandler
//    public void onLeave(PlayerQuitEvent event) {
//        Toggle.removeToggle(e.getPlayer().getName());
//        Player player = event.getPlayer();
//        MenuHolder.removeMenu(DisplayInventoryGUI.getMenuName(player));
//        MenuHolder.removeMenu(DisplayEnderChestGUI.getMenuName(player));
//        MenuHolder.removeMenu(DisplayItemGUI.getMenuName(player));
//    }
}
