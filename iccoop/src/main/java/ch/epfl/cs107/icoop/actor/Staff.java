package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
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
    private ICoopPlayer carrier;

    public Staff(Area area, Orientation orientation, DiscreteCoordinates position, boolean element) {
        super(area, orientation, position, element);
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
        if (isCollected()){

        }
        else {
            animation.update(deltaTime);
        }
    }

    public void draw(Canvas canvas){
        if (!isCollected()) animation.draw(canvas);
    }


    public void shoot(DiscreteCoordinates position, Orientation orientation) {
        DiscreteCoordinates targetPosition = position.jump(orientation.toVector());
        Ball ball = new Ball(getOwnerArea(), orientation, targetPosition, 1, 30, element());
        if (getOwnerArea().canEnterAreaCells(ball, List.of(targetPosition))) {
            ball.enterArea(getOwnerArea(), targetPosition);
        }
    }

    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction){
        if (v==null);
        else ((ICoopInteractionVisitor) v).interactWith (this, isCellInteraction );
    }





}
