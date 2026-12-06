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
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

public class DisplayEnderChestGUI extends DisplayGUI {
    public static Component generate(Player player) {
        if (!ConfigUtil.mainConfig.display.enderchest.enabled) {
            return null;
        }
        if (!player.hasPermission(ConfigUtil.mainConfig.display.enderchest.permission)) {
            return null;
        }

        Component hover = MessageUtil.component(player, ConfigUtil.langConfig.clickToLook);

        String command = "/chat open " + new DisplayEnderChestGUI(player).menuName;

        String updatedMessage = ConfigUtil.mainConfig.display.enderchest.format;

        return MessageUtil.deserialize(player, updatedMessage)
                .hoverEvent(HoverEvent.showText(hover))
                .clickEvent(ClickEvent.runCommand(command));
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

        Bukkit.getScheduler().runTaskLater(TorosamyChat.instance,
                ()-> MenuHolder.removeMenu(this.getMenuName()),
                ConfigUtil.mainConfig.display.enderchest.autoCancelSecond * 20L
        );
    }

    @Override
    protected void handleClick(InventoryClickEvent event, Player player) {
        return;
    }
}
