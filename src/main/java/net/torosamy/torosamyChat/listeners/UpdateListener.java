package net.torosamy.torosamyChat.listeners;

import net.torosamy.torosamyChat.api.TorosamyChatAPI;
import net.torosamy.torosamyChat.item.ItemDisplayHolder;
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
    
    @EventHandler
    public void onLeave(PlayerQuitEvent e) {
//        Toggle.removeToggle(e.getPlayer().getName());
        ItemDisplayHolder.removeDisplayInventory(e.getPlayer().getName());
    }
}
