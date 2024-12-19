package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.handler.ICoopInventory;
import ch.epfl.cs107.play.areagame.actor.CollectableAreaEntity;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;

import java.util.Collections;
import java.util.List;




public abstract class ICoopCollectable extends CollectableAreaEntity implements ICoopActor {
    private boolean hasLeftArea = false;

    /**
     * Constructs a new collectable item at a specific area and position.
     *
     * @param area The area where the collectable is located.
     * @param position The position of the collectable within the area.
     */
    public ICoopCollectable(Area area, DiscreteCoordinates position) {
        super(area, Orientation.DOWN, position);
    }

    /**
     * Constructor for chest items(that do not need coordinates of their own
     * @param area of belonging
     */
    public ICoopCollectable(Area area){
        this(area, new DiscreteCoordinates(0,0));
    }
    /**
     * Updates the collectable's state. If it has been collected, it leaves the area.
     *
     * @param deltaTime The time elapsed since the last update.
     */
    public void update(float deltaTime){
        if (isCollected()) leaveArea();
    }



    /**
     * Determines whether the collectable can take up space in a cell.
     * In this case, the collectable does not occupy space in a cell.
     *
     * @return False, since the collectable doesn't take up space in a cell.
     */
    @Override
    public boolean takeCellSpace() {
        return false;
    }

    /**
     * Checks whether the collectable is interactable when the player is in the same cell.
     *
     * @return True if the collectable is not collected yet and can be interacted with, false otherwise.
     */
    public boolean isCellInteractable() {
        return !isCollected();
    }

    /**
     * Checks whether the collectable is interactable from the view.
     * In this case, the collectable is not view-interactable.
     *
     * @return False, since the collectable is not interactable from the view.
     */
    public boolean isViewInteractable() {
        return false;
    }

    /**
     * to collect elements from a Chest
     * @param player: the player collecting the items
     * @param inventory: the inventory into which the item should be added
     * @param element: for the Elemental entities, to check if elements are compatible
     */
    public void collect(ICoopPlayer player, ICoopInventory inventory, boolean element){}


    /**
     * Gets the current cells the collectable occupies. This returns a list containing
     * the main cell coordinates where the collectable is located.
     *
     * @return A list of DiscreteCoordinates representing the current cells of the collectable.
     */
    public List<DiscreteCoordinates> getCurrentCells() {
        return Collections.singletonList(getCurrentMainCellCoordinates());
    }

    /**
     * Enters the specified area at the given position, registering the collectable in the area
     * and setting its current position.
     *
     * @param area The area where the collectable enters.
     * @param position The position where the collectable should be placed.
     */
    public void enterArea(Area area, DiscreteCoordinates position) {
        area.registerActor(this);
        setOwnerArea(area);
        setCurrentPosition(position.toVector());
    }

    /**
     * Leaves the current area, unregistering the collectable from the area and
     * clearing the reference to the owner area.
     * The collectable can only leave the area once.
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
     * Accepts an interaction from a visitor. This method is used to handle interactions
     * between this entity and the others in the game.
     * This will be overridden in all classes extending this one.
     * @param v                The visitor interacting with the entity (cannot be null).
     * @param isCellInteraction A boolean indicating whether the interaction is cell-based.
     */
    public abstract void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction);
}
