package net.torosamy.torosamyChat.item;


import org.bukkit.inventory.Inventory;


public class DisplayInventory {
    private Inventory inventory;
    
    private String uuid;
    
    private String ownerName;

    public DisplayInventory(Inventory inventory, String uuid, String ownerName) {
        this.inventory = inventory;
        this.uuid = uuid;
        this.ownerName = ownerName;
    }

    public Inventory getInventory() {
        return inventory;
    }

    public String getUuid() {
        return uuid;
    }

    public String getOwnerName() {
        return ownerName;
    }
}
