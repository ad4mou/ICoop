package ch.epfl.cs107.icoop.handler;

import ch.epfl.cs107.play.areagame.handler.Inventory;

import ch.epfl.cs107.play.areagame.handler.InventoryItem;

import java.util.ArrayList;
import java.util.List;

public class ICoopInventory extends Inventory {
    private static final String DEFAULT_POCKET_NAME = "Main Pocket";
    private List<ICoopItem> items = new ArrayList<>();


    public ICoopInventory() {
        super(DEFAULT_POCKET_NAME);
    }
    public ICoopInventory(ICoopInventory inventory) {
        this();
        for (ICoopItem items : inventory.items) {
            this.items.add(items);
        }

    }



}