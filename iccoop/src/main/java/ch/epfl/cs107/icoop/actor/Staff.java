package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.icoop.handler.ICoopInventory;
import ch.epfl.cs107.icoop.handler.ICoopItem;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.Actor;
import ch.epfl.cs107.play.engine.actor.Animation;
import ch.epfl.cs107.play.engine.actor.OrientedAnimation;
import ch.epfl.cs107.play.engine.actor.RPGSprite;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.RegionOfInterest;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.window.Canvas;

import java.util.List;

public class Staff  extends ElementalItem{
    private static final int ANIMATION_DURATION = 32;
    private static final int ANIMATION_FRAMES = 8;
    private Animation animation;


    public Staff(Area area, DiscreteCoordinates position, boolean element) {
        super(area, Orientation.DOWN, position, element);
        String spriteName;
        if (element) spriteName = "icoop/staff_water";
        else spriteName = "icoop/staff_fire";
        RPGSprite[] sprites = new RPGSprite[8];
        for (int i = 0; i < 8; i++) {
            sprites[i] = new RPGSprite(spriteName , 2, 2, this ,
                        new RegionOfInterest(i * 32, 0, 32, 32), new Vector(-0.5f, 0));}
        animation = new Animation ( ANIMATION_DURATION /ANIMATION_FRAMES , sprites );
    }


    @Override
    public void update(float deltaTime) {
        animation.update(deltaTime);
        super.update(deltaTime);
    }

    public void draw(Canvas canvas){
        if (!isCollected()) animation.draw(canvas);
    }

    @Override
    public void collect(ICoopInventory inventory, boolean element) {
        if (element() == element) {
            if (element()) inventory.addPocketItem(ICoopItem.WATER_STAFF, 1);
            else inventory.addPocketItem(ICoopItem.FIRE_STAFF, 1);
            super.collect();
        }
    }


    public void shoot(Area area, DiscreteCoordinates position, Orientation orientation) {
        DiscreteCoordinates targetPosition = position.jump(orientation.toVector());
        Ball ball = new Ball(area, orientation, targetPosition, 1, element());
        if (area.canEnterAreaCells(ball, List.of(targetPosition))) {
            ball.enterArea(area, targetPosition);
        }
    }


    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction){
        if (v==null);
        else ((ICoopInteractionVisitor) v).interactWith (this, isCellInteraction );
    }

}
