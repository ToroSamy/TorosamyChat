package net.torosamy.torosamyChat.item;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.event.HoverEvent;
import net.torosamy.torosamyChat.TorosamyChat;
import net.torosamy.torosamyChat.utils.ConfigUtil;
import net.torosamy.torosamyCore.menu.MenuHolder;
import net.torosamy.torosamyCore.utils.MessageUtil;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.jspecify.annotations.NonNull;

public class DisplayEnderChestGUI extends DisplayGUI {
    public static Component generate(Player player) {
        if (!ConfigUtil.mainConfig.display.enderchest.enabled) {
            return null;
        }
        if (!player.hasPermission(ConfigUtil.mainConfig.display.enderchest.permission)) {
            return null;
        }


        String command = "/chat open " + new DisplayEnderChestGUI(player).menuName;

        String updatedMessage = ConfigUtil.mainConfig.display.enderchest.format;

        return MessageUtil.component(player, updatedMessage, ConfigUtil.langConfig.clickToLook, command);
    }


    private DisplayEnderChestGUI(Player player) {
        super(player, 27);

        Inventory enderChest = player.getEnderChest();

        ItemStack[] enderContents = enderChest.getContents();
        for (int i = 0; i < enderContents.length; i++) {
            if (enderContents[i] != null) {
                inventory.setItem(i, enderContents[i].clone());
            }
        }

        register(false);

        Bukkit.getScheduler().runTaskLater(TorosamyChat.getInstance(),
                ()-> MenuHolder.removeMenu(this.getMenuName()),
                ConfigUtil.mainConfig.display.enderchest.autoCancelSecond * 20L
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
