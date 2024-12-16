package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.icoop.handler.ICoopInventory;
import ch.epfl.cs107.play.areagame.actor.CollectableAreaEntity;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;

import java.util.Collections;
import java.util.List;

/*
 *	Author:      Adam
 */
public abstract class ICoopCollectable extends CollectableAreaEntity implements ICoopActor {
    private boolean hasLeftArea = false;

    public ICoopCollectable(Area area, Orientation orientation, DiscreteCoordinates position) {
        super(area, orientation, position);
    }

    public void update(float deltaTime){
        if (isCollected()) leaveArea();
    }



    @Override
    public boolean takeCellSpace() {
        return false;
    }

    public boolean isCellInteractable() {
        return !isCollected();
    }

    public boolean isViewInteractable() {
        return false;
    }

    /**
     * to collect elements from a Chest
     * @param inventory: the inventory into which the item should be added
     * @param element: for the Elemental entities, to check if elements are compatible
     */
    public void collect(ICoopInventory inventory, boolean element){}

    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        if (v == null) ;
        else ((ICoopInteractionVisitor) v).interactWith(this, isCellInteraction);
    }

    public List<DiscreteCoordinates> getCurrentCells() {
        return Collections.singletonList(getCurrentMainCellCoordinates());
    }

    public void enterArea(Area area, DiscreteCoordinates position) {
        area.registerActor(this);
        setOwnerArea(area);
        setCurrentPosition(position.toVector());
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
}
