package net.torosamy.torosamyChat.item;

import net.torosamy.torosamyChat.utils.ConfigUtil;
import net.torosamy.torosamyCore.utils.MessageUtil;
import net.torosamy.torosamyCore.inventory.InventoryBlockerHolder;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;

import java.util.*;

public class ItemDisplayHolder{
    private static final List<DisplayInventory> displayInventories = new ArrayList<>();

    public static void clearInventories() {
        displayInventories.clear();
    }
    
    public static UUID createItemDisplay(Player player) {
        Inventory displayInv = Bukkit.createInventory(InventoryBlockerHolder.INVENTORY_BLOCKER_HOLDER, 9, MessageUtil.format(ConfigUtil.langConfig.inventoryTitle));
        
        ItemStack itemToDisplay = player.getEquipment().getItemInMainHand();
        
        if (itemToDisplay.getType().isItem()) {
            displayInv.setItem(4, itemToDisplay.clone());
        }
        
        UUID displayId = UUID.randomUUID();
        
        displayInventories.add(new DisplayInventory(displayInv, displayId.toString(), player.getName()));
        
        return displayId;
    }


    
    public static UUID createPlayerInventoryDisplay(Player player) {
        UUID displayId = UUID.randomUUID();
        PlayerInventory pInv = player.getInventory();
        
        Inventory displayInv = Bukkit.createInventory(InventoryBlockerHolder.INVENTORY_BLOCKER_HOLDER, 45, MessageUtil.format(ConfigUtil.langConfig.inventoryTitle));
        
        ItemStack[] contents = pInv.getContents();
        for (int i = 0; i < 36; i++) {
            if (contents[i] != null) {
                displayInv.setItem(i + 9, contents[i].clone());
            }
        }


        ItemStack[] armor = pInv.getArmorContents();
        displayInv.setItem(0, armor[3] != null ? armor[3].clone() : null);
        displayInv.setItem(1, armor[2] != null ? armor[2].clone() : null);
        displayInv.setItem(2, armor[1] != null ? armor[1].clone() : null);
        displayInv.setItem(3, armor[0] != null ? armor[0].clone() : null);

        displayInv.setItem(8, pInv.getItemInOffHand().clone());

        displayInventories.add(new DisplayInventory(displayInv, displayId.toString(), player.getName()));
        return displayId;
    }

    
    public static UUID createEnderChestDisplay(Player player) {
        UUID displayId = UUID.randomUUID();
        
        Inventory enderInv = player.getEnderChest();
        Inventory displayInv = Bukkit.createInventory(InventoryBlockerHolder.INVENTORY_BLOCKER_HOLDER, enderInv.getSize(), MessageUtil.format(ConfigUtil.langConfig.inventoryTitle));
        
        ItemStack[] enderContents = enderInv.getContents();
        for (int i = 0; i < enderContents.length; i++) {
            if (enderContents[i] != null) {
                displayInv.setItem(i, enderContents[i].clone());
            }
        }

        displayInventories.add(new DisplayInventory(displayInv, displayId.toString(), player.getName()));
        return displayId;
    }

    public static Inventory getInventory(String displayId) {
        for (DisplayInventory displayInventory : displayInventories) {
            if (displayInventory.getUuid().equals(displayId)) {
                return displayInventory.getInventory();
            }
        }
        return null;
    }
    
    public static void removeDisplayInventory(String playerName) {
        displayInventories.removeIf(inventory -> inventory.getOwnerName().equals(playerName));
    }
}