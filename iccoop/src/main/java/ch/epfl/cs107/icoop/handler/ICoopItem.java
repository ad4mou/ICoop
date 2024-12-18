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

    /**
     * Constructor for a cooperative item.
     *
     * @param name        the readable name of the item.
     * @param spriteName  the path to the sprite of the item.
     */
    ICoopItem(String name, String spriteName) {
        this.name = name;
        this.spriteName = spriteName;
    }

    /**
     * Returns the readable name of the item.
     *
     * @return the name of the item.
     */
    @Override
    public String getName() {
        return name;
    }

    /**
     * Returns the default pocket ID for the item.
     * Currently, all items return `0`.
     *
     * @return the pocket ID, always `0`.
     */
    @Override
    public int getPocketId() {
        return 0;
    }

    /**
     * Returns the path to the sprite of the item.
     *
     * @return the path to the sprite.
     */
    public String getSpriteName() {
        return spriteName;
    }

    /**
     * Retrieves an item from the enumeration based on its readable name.
     *
     * @param name the readable name of the item to search for.
     * @return the corresponding item, or {@code null} if no item matches.
     */
    public ICoopItem getItem(String name){
        for (ICoopItem item : ICoopItem.values()) {
            if (item.getName().equals(name)) return item;
        }
        return null;
    }



}
