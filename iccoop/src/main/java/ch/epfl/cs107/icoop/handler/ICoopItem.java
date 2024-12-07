package ch.epfl.cs107.icoop.handler;

import ch.epfl.cs107.play.areagame.handler.InventoryItem;
import ch.epfl.cs107.play.engine.actor.Sprite;

public enum ICoopItem implements InventoryItem {
    SWORD("Sword", "sword.icon"),
    FIRE_KEY("Fire Key", "key_red"),
    WATER_KEY("Water Key", "key_blue"),
    FIRE_STAFF("Fire Staff", "staff_fire.icon"),
    WATER_STAFF("Water Staff", "staff_water.icon"),
    EXPLOSIVE("Explosive", "explosive");

    private final String name;
    private final String spriteName;
    private final Sprite sprite;

    ICoopItem(String name, String spriteName) {
        this.name = name;
        this.spriteName = spriteName;
        this.sprite = new Sprite(spriteName,1,1, this.getSprite());
    }

    @Override
    public String getName() {
        return name;
    }
    @Override
    public int getPocketId() {
        return 0;
    }

    public Sprite getSprite() {
        return sprite;
    }

}
