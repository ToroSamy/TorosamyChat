package net.torosamy.torosamyChat.item;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.event.HoverEvent;
import net.torosamy.torosamyChat.TorosamyChat;
import net.torosamy.torosamyChat.api.TorosamyChatAPI;
import net.torosamy.torosamyChat.utils.ConfigUtil;
import net.torosamy.torosamyCore.menu.MenuHolder;
import net.torosamy.torosamyCore.utils.MessageUtil;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.jspecify.annotations.NonNull;

import java.util.UUID;

public class DisplayInventoryGUI extends DisplayGUI {
    public static Component generate(Player player) {
        if (!ConfigUtil.mainConfig.display.inventory.enabled) {
            return null;
        }
        if (!player.hasPermission(ConfigUtil.mainConfig.display.inventory.permission)) {
            return null;
        }

        DisplayInventoryGUI gui = new DisplayInventoryGUI(player);

        String command = "/chat open " + gui.menuName;

        String updatedMessage = ConfigUtil.mainConfig.display.inventory.format;

        return MessageUtil.component(player, updatedMessage, ConfigUtil.langConfig.clickToLook, command);
    }

    private DisplayInventoryGUI(Player player) {
        super(player, 45);

        PlayerInventory playerInventory = player.getInventory();

        ItemStack[] contents = playerInventory.getContents();
        for (int i = 0; i < 36; i++) {
            if (contents[i] != null) {
                inventory.setItem(i + 9, contents[i].clone());
            }
        }

        ItemStack[] armor = playerInventory.getArmorContents();
        inventory.setItem(0, armor[3] != null ? armor[3].clone() : null);
        inventory.setItem(1, armor[2] != null ? armor[2].clone() : null);
        inventory.setItem(2, armor[1] != null ? armor[1].clone() : null);
        inventory.setItem(3, armor[0] != null ? armor[0].clone() : null);

        inventory.setItem(8, playerInventory.getItemInOffHand().clone());

        register(false);

        Bukkit.getScheduler().runTaskLater(TorosamyChat.getInstance(),
                ()-> MenuHolder.removeMenu(this.getMenuName()),
                ConfigUtil.mainConfig.display.inventory.autoCancelSecond * 20L
        );
    }

    @Override
    protected void handleClick(@NonNull InventoryClickEvent event, @NonNull Player player) {
        return;
    }

    @Override
    protected void handleCloseGUI(@NonNull InventoryCloseEvent event, @NonNull Player player) {
        return;
    }
}
