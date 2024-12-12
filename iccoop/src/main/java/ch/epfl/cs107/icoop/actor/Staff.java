package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.engine.actor.Actor;
import ch.epfl.cs107.play.engine.actor.Animation;
import ch.epfl.cs107.play.engine.actor.RPGSprite;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.RegionOfInterest;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.window.Canvas;

public class Staff  extends ElementalItem{
    private static final int ANIMATION_DURATION = 12;
    private final StaffType type;
    private String name;
    private String spriteName;
    private RPGSprite[] sprites;
    private boolean hasLeftArea;
    private Animation animation;


    public enum StaffType {
        FIRE, WATER
    }
    public Staff(Area area, Orientation orientation, DiscreteCoordinates position, boolean element) {
        super(area, orientation, position, element);
        if (element) {this.type = StaffType.WATER;
            name = "icoop/magicWaterProjectile";
            spriteName = "staff_water";}
        else {this.type = StaffType.FIRE;
            name = "icoop/magicFireProjectile"; // n existe pas
            spriteName = "staff_fire";}

        sprites = new RPGSprite[8];
        for (int i = 0; i < 8; i++) {
            sprites[i] = new RPGSprite(spriteName , 2, 2, this , new RegionOfInterest(i *
                    32, 0, 32, 32), new Vector(-0.5f, 0));}

        animation = new Animation(name , 4, 1, 1, this , 32, 32,
                ANIMATION_DURATION/4, true);
        hasLeftArea = false;
    }


    public StaffType getType() {
        return type;
    }
    @Override
    public void update(float deltaTime) {
        super.update(deltaTime);

    }



    public void leaveArea() {
        if (!hasLeftArea) {
            if (getOwnerArea() != null) {
                getOwnerArea().unregisterActor(this); // Unregister the actor
                setOwnerArea(null); // Clear the reference to the owner area
            }
            hasLeftArea = true;
        }
    }

    public void draw(Canvas canvas){
        animation.draw(canvas);
    }





}
