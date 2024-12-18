package ch.epfl.cs107.icoop.handler;

import ch.epfl.cs107.play.areagame.handler.Inventory;

import ch.epfl.cs107.play.areagame.handler.InventoryItem;

import java.util.ArrayList;
import java.util.List;

public class ICoopInventory extends Inventory {
    private static final String DEFAULT_POCKET_NAME = "Main Pocket";


    public ICoopInventory() {
        super(DEFAULT_POCKET_NAME);
    }
    public ICoopInventory(ICoopInventory inventory) {
        this();

        if (inventory.contains(ICoopItem.SWORD)) this.addPocketItem(ICoopItem.SWORD, 1);
        if (inventory.contains(ICoopItem.FIRE_KEY)) this.addPocketItem(ICoopItem.FIRE_KEY, 1);
        if (inventory.contains(ICoopItem.WATER_KEY)) this.addPocketItem(ICoopItem.WATER_KEY, 1);
        if (inventory.contains(ICoopItem.FIRE_STAFF)) this.addPocketItem(ICoopItem.FIRE_STAFF, 1);
        if (inventory.contains(ICoopItem.WATER_STAFF)) this.addPocketItem(ICoopItem.WATER_STAFF, 1);

        int count = 0;
        while (inventory.contains(ICoopItem.EXPLOSIVE)) {
            if (inventory.removePocketItem(ICoopItem.EXPLOSIVE, 1)) count++;
        }
        //we add it back to the inventory
        if (count > 0) {
            inventory.addPocketItem(ICoopItem.EXPLOSIVE, count);
            this.addPocketItem(ICoopItem.EXPLOSIVE, count);
        }


        count = 0;
        while (inventory.contains(ICoopItem.FIRE_ORB)) {
            if (inventory.removePocketItem(ICoopItem.FIRE_ORB, 1)) count++;
        }
        if (count>0) {
            inventory.addPocketItem(ICoopItem.FIRE_ORB, count);
            this.addPocketItem(ICoopItem.FIRE_ORB, count);
        }
        count = 0;
        while (inventory.contains(ICoopItem.WATER_ORB)) {
            if (inventory.removePocketItem(ICoopItem.WATER_ORB, 1)) count++;
        }
        if (count > 0) {
            inventory.addPocketItem(ICoopItem.WATER_ORB, count);
            this.addPocketItem(ICoopItem.WATER_ORB, count);
        }

    }

    public ICoopInventory clone() {
        return new ICoopInventory(this);
    }




}