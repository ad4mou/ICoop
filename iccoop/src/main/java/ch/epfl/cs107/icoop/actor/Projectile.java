package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.play.areagame.actor.MovableAreaEntity;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.engine.actor.Entity;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.Vector;

public abstract class Projectile extends MovableAreaEntity {
    private final int speed;
    private final int maxDistance;
    private int distanceTraveled = 0;

    public Projectile(Area area, Orientation orientation, DiscreteCoordinates coords, int speed, int maxDistance) {
        super(area, orientation, coords);
        this.speed = speed;
        this.maxDistance = maxDistance;
    }

    @Override
    public void update(float deltaTime) {
        if (distanceTraveled >= maxDistance) {
            disappear();
        } else {
            move(speed);
            distanceTraveled++;
        }
    }

    protected void disappear() {
        getOwnerArea().unregisterActor(this);
    }

    protected abstract void interactWith(Entity entity);
}

