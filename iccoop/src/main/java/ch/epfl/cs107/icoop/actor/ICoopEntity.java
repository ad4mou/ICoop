package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.play.areagame.actor.AreaEntity;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;

import java.util.Collections;
import java.util.List;

public abstract class ICoopEntity extends AreaEntity implements ICoopActor {
    private boolean hasLeftArea = false;

    /**
     * Constructs an ICoopEntity with a specified area, orientation, and position.
     *
     * @param area The area the entity will be part of.
     * @param orientation The orientation of the entity.
     * @param position The position of the entity within the area.
     */
    public ICoopEntity(Area area, Orientation orientation, DiscreteCoordinates position){
        super(area, orientation, position);
    }

    /**
     * Constructor for chest items(that do not need coordinates of their own
     * @param area of belonging
     */
    public ICoopEntity(Area area){
        this(area, Orientation.DOWN, new DiscreteCoordinates(0,0));
    }

    /**
     * Enters the specified area at the given position, registering the entity in the area
     * and setting its current position.
     *
     * @param area The area where the entity enters.
     * @param position The position where the entity should be placed.
     */
    public void enterArea(Area area, DiscreteCoordinates position) {
        area.registerActor(this);
        setOwnerArea(area);
        setCurrentPosition(position.toVector());
    }

    /**
     * Leaves the current area, unregistering the entity from the area and
     * clearing the reference to the owner area. The entity can only leave the area once.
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
     * Gets the current cells the entity occupies. This returns a list containing
     * the main cell coordinates where the entity is located.
     *
     * @return A list of DiscreteCoordinates representing the current cells of the entity.
     */
    @Override
    public List<DiscreteCoordinates> getCurrentCells(){
        return Collections.singletonList(getCurrentMainCellCoordinates());
    }

    /**
     * Determines whether the entity can interact with other entities when in the same cell.
     *
     * @return True, since the entity is interactable in the cell.
     */
    @Override
    public boolean isCellInteractable(){ return true;}

    /**
     * Determines whether the entity is interactable from the view.
     *
     * @return False, since the entity is not interactable from the view.
     */
    @Override
    public boolean isViewInteractable(){ return false;}

    /**
     * Determines whether the entity occupies space in a cell.
     *
     * @return False, since the entity does not occupy space in a cell.
     */
    @Override
    public boolean takeCellSpace(){ return false;}

    /**
     * Accepts an interaction from a visitor. This method is used to handle interactions
     * between this entity and the others in the game.
     * This will be overridden in all classes extending this one.
     * @param v                The visitor interacting with the entity (cannot be null).
     * @param isCellInteraction A boolean indicating whether the interaction is cell-based.
     */
    public abstract void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction);

}
