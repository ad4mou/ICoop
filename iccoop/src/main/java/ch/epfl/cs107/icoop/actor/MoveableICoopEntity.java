package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.handler.ICoopInventory;
import ch.epfl.cs107.play.areagame.actor.Interactor;
import ch.epfl.cs107.play.areagame.actor.MovableAreaEntity;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;

import java.util.Collections;
import java.util.List;

/*
 *	Author:      Adam
 */
public abstract class MoveableICoopEntity extends MovableAreaEntity implements Interactor, ICoopActor {
    private boolean hasLeftArea = false;

    /**
     * Constructs a new movable entity with the specified area, orientation, and position.
     *
     * @param area The area the entity belongs to.
     * @param orientation The orientation of the entity in the area.
     * @param position The initial position of the entity in the area.
     */
    public MoveableICoopEntity(Area area, Orientation orientation, DiscreteCoordinates position){
        super(area, orientation, position);
    }
    /**
     * makes the player enter a given area
     * @param area     (Area):  the area to be entered, not null
     * @param position (DiscreteCoordinates): initial position in the entered area, not null
    */
    public void enterArea(Area area, DiscreteCoordinates position) {
        area.registerActor(this);
        setOwnerArea(area);
        setCurrentPosition(position.toVector());
        resetMotion();
    }


    /**
     * Leave an area by unregistering this player
     */
    public void leaveArea() {
        if (!hasLeftArea) {
            if (getOwnerArea() != null) {
                getOwnerArea().unregisterActor(this); // Unregister the actor
                setOwnerArea(null); // Clear the reference to the owner area
            }
            hasLeftArea = true;
        }
    }

    /**
     * Returns the current cells occupied by this entity.
     * This method is used to interact with the surrounding area and detect if the entity takes up any space.
     *
     * @return A list containing the coordinates of the cells this entity occupies.
     */
    @Override
    public List<DiscreteCoordinates> getCurrentCells(){
        return Collections.singletonList(getCurrentMainCellCoordinates());
    }

    /**
     * Returns the coordinates of the cells that this entity can interact with in its field of view.
     * This method is typically used to determine potential interactions with objects or actors nearby.
     *
     * @return A list containing the coordinates of the cells in the entity's field of view.
     */
    @Override
    public List<DiscreteCoordinates> getFieldOfViewCells() {
        return Collections.singletonList(getCurrentMainCellCoordinates().jump(getOrientation().toVector()));
    }

    /**
     * Indicates whether the entity can be interacted with from the current cell.
     *
     * @return {@code true} if the entity can interact with the cell, otherwise {@code false}.
     */
    @Override
    public boolean isCellInteractable(){ return true;}

    /**
     * Indicates whether the entity can be interacted with from the view.
     *
     * @return {@code true} if the entity can interact from the view, otherwise {@code false}.
     */
    @Override
    public boolean isViewInteractable(){ return true;}

    /**
     * Indicates whether the entity wants interaction from the view.
     * This method is used to decide if the entity can be interacted with from a distance.
     *
     * @return {@code true} if the entity wants to interact from the view, otherwise {@code false}.
     */
    @Override
    public boolean wantsViewInteraction() {return true;}

    /**
     * Indicates whether the entity wants interaction from the cell.
     * This method is used to decide if the entity can be interacted with while in the same cell.
     *
     * @return {@code true} if the entity wants to interact from the cell, otherwise {@code false}.
     */
    @Override
    public boolean wantsCellInteraction() {return true;}

    /**
     * Indicates whether the entity occupies a cell and can take up space.
     * This method returns {@code true} by default, but can be overridden for specific behaviors.
     *
     * @return {@code true} if the entity can take cell space, otherwise {@code false}.
     */
    @Override
    public boolean takeCellSpace(){ return true;}

    /**
     * Accepts an interaction from a visitor. This method is used to handle interactions
     * between this entity and the others in the game.
     * This will be overridden in all classes extending this one.
     * @param v                The visitor interacting with the entity (cannot be null).
     * @param isCellInteraction A boolean indicating whether the interaction is cell-based.
     */
    public abstract void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction);



}
