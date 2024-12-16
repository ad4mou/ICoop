package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.actor.Interactor;
import ch.epfl.cs107.play.areagame.actor.MovableAreaEntity;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.Entity;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.Vector;

import java.util.Collections;
import java.util.List;


public abstract class Projectile extends MoveableICoopEntity implements Unstoppable {
    private final int speed;
    private int distanceLeft;
    private final int MOVE_DURATION = 6;

    public Projectile(Area area, Orientation orientation, DiscreteCoordinates coords, int speed, int Distance) {
        super(area, orientation, coords);
        this.speed = speed;
        this.distanceLeft = Distance;
        resetMotion();
    }

    @Override
    public void update(float deltaTime) {
        if (distanceLeft <= 0) {
            leaveArea();
        }
        else {
            move(MOVE_DURATION/speed);
            distanceLeft--;
        }
        super.update(deltaTime);
    }

    public void acceptInteraction(AreaInteractionVisitor visitor, boolean isCellInteraction) {}

    @Override
    public boolean isCellInteractable(){ return false;}

    @Override
    public boolean isViewInteractable(){ return false;}

    @Override
    public boolean wantsViewInteraction() {return false;}

    @Override
    public boolean takeCellSpace() { return false;}


}

