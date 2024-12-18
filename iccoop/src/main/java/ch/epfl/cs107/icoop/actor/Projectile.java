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

    /**
     * Creates a new Projectile with specified parameters.
     *
     * @param area        The area the projectile belongs to (cannot be null).
     * @param orientation The orientation in which the projectile is moving (cannot be null).
     * @param coords      The coordinates of the projectile's initial position (cannot be null).
     * @param speed       The speed at which the projectile moves.
     * @param Distance    The distance the projectile can travel before leaving the area.
     */
    public Projectile(Area area, Orientation orientation, DiscreteCoordinates coords, int speed, int Distance) {
        super(area, orientation, coords);
        this.speed = speed;
        this.distanceLeft = Distance;
        resetMotion();
    }

    /**
     * Updates the projectile's state, including its movement and distance.
     * The projectile moves for a duration determined by its speed and decreases
     * its remaining travel distance. Once the distance is exhausted, the projectile
     * leaves the area.
     *
     * @param deltaTime The time elapsed since the last update.
     */
    @Override
    public void update(float deltaTime) {
        if ((distanceLeft <= 0)|| (!getOwnerArea().canEnterAreaCells(this,List.of(getCurrentMainCellCoordinates().jump(getOrientation().toVector()))))) {
            leaveArea();
        }
        else {
            move(MOVE_DURATION/speed);
            distanceLeft--;
        }
        super.update(deltaTime);
    }


    /**
     * Accepts an interaction from a visitor. This method is overridden to provide
     * specific logic for how the projectile interacts with other entities.
     *
     * @param visitor            The visitor interacting with the projectile (cannot be null).
     * @param isCellInteraction A boolean indicating whether the interaction is cell-based.
     */
    public void acceptInteraction(AreaInteractionVisitor visitor, boolean isCellInteraction) {}

    /**
     * Returns whether the projectile can interact with other entities in the cell.
     * In this case, the projectile does not interact with other entities in cells.
     *
     * @return {@code false} since the projectile cannot interact with cells.
     */
    @Override
    public boolean isCellInteractable(){ return false;}

    /**
     * Returns whether the projectile can interact with other entities in the view.
     * In this case, the projectile does not interact with other entities in the view.
     *
     * @return {@code false} since the projectile cannot interact with the view.
     */
    @Override
    public boolean isViewInteractable(){ return false;}

    /**
     * Returns whether the projectile wants to interact with entities in the view.
     * In this case, the projectile does not interact with the view.
     *
     * @return {@code false} since the projectile does not want to interact with the view.
     */
    @Override
    public boolean wantsViewInteraction() {return false;}

    /**
     * Returns whether the projectile takes up space in a cell.
     * In this case, the projectile does not take up cell space.
     *
     * @return {@code false} since the projectile does not take up cell space.
     */
    @Override
    public boolean takeCellSpace() { return false;}


}

