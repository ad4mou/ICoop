package ch.epfl.cs107.icoop.handler;

import ch.epfl.cs107.play.areagame.handler.InventoryItem;
import ch.epfl.cs107.play.engine.actor.Sprite;

public enum ICoopItem implements InventoryItem {
    SWORD("Sword", "icoop/sword.icon"),
    FIRE_KEY("Fire Key", "icoop/key_red"),
    WATER_KEY("Water Key", "icoop/key_blue"),
    FIRE_STAFF("Fire Staff", "icoop/staff_fire.icon"),
    WATER_STAFF("Water Staff", "icoop/staff_water.icon"),
    EXPLOSIVE("Explosive", "icoop/explosive"),
    FIRE_ORB("Fire Orb", "icoop/orb"),
    WATER_ORB("Water Orb", "icoop/orb"),;




    private final String name;
    private final String spriteName;

    ICoopItem(String name, String spriteName) {
        this.name = name;
        this.spriteName = spriteName;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getPocketId() {
        return 0;
    }

    public String getSpriteName() {
        return spriteName;
    }

    public ICoopItem getItem(String name){
        for (ICoopItem item : ICoopItem.values()) {
            if (item.getName().equals(name)) return item;
        }
        return null;
    }



}
