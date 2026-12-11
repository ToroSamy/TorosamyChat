package net.torosamy.torosamyChat.item;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.event.HoverEvent;
import net.torosamy.torosamyChat.TorosamyChat;
import net.torosamy.torosamyChat.api.TorosamyChatAPI;
import net.torosamy.torosamyChat.utils.ConfigUtil;
import net.torosamy.torosamyCore.api.TorosamyCoreAPI;
import net.torosamy.torosamyCore.menu.MenuHolder;
import net.torosamy.torosamyCore.utils.MessageUtil;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.inventory.ItemStack;
import org.jspecify.annotations.NonNull;

import java.util.UUID;

public class DisplayItemGUI extends DisplayGUI {
    public static Component generate(Player player) {
        if (!ConfigUtil.mainConfig.display.item.enabled) {
            return null;
        }
        if (!player.hasPermission(ConfigUtil.mainConfig.display.item.permission)) {
            return null;
        }

        String command = "/chat open " + new DisplayItemGUI(player).menuName;

        String updatedMessage = ConfigUtil.mainConfig.display.item.format.replace(
                "%item%",
                TorosamyCoreAPI.getDisplayName(player.getEquipment().getItemInMainHand())
        );

        return MessageUtil.component(player, updatedMessage, ConfigUtil.langConfig.clickToLook, command);
    }


    private DisplayItemGUI(Player player) {
        super(player, 9);

        ItemStack item = player.getEquipment().getItemInMainHand();

        if (item.getType().isItem()) {
            inventory.setItem(4, item.clone());
        }
        register(false);

        Bukkit.getScheduler().runTaskLater(TorosamyChat.getInstance(),
                ()-> MenuHolder.removeMenu(this.getMenuName()),
                ConfigUtil.mainConfig.display.item.autoCancelSecond * 20L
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
