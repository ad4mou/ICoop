package ch.epfl.cs107.icoop.handler;

import ch.epfl.cs107.play.areagame.handler.Inventory;

import ch.epfl.cs107.play.areagame.handler.InventoryItem;

public class ICoopInventory extends Inventory {
    private static final String DEFAULT_POCKET_NAME = "Main Pocket";

    public ICoopInventory() {
        super(DEFAULT_POCKET_NAME);
    }



}