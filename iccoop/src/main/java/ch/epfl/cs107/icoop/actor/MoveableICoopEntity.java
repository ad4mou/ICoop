package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.play.areagame.actor.Interactor;
import ch.epfl.cs107.play.areagame.actor.MovableAreaEntity;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;

import java.util.Collections;
import java.util.List;

/*
 *	Author:      Adam
 */
public abstract class MoveableICoopEntity extends MovableAreaEntity implements Interactor, ICoopActor {
    private boolean hasLeftArea = false;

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

    @Override
    public List<DiscreteCoordinates> getCurrentCells(){
        return Collections.singletonList(getCurrentMainCellCoordinates());
    }

    @Override
    public List<DiscreteCoordinates> getFieldOfViewCells() {
        return Collections.singletonList(getCurrentMainCellCoordinates().jump(getOrientation().toVector()));
    }

    @Override
    public boolean isCellInteractable(){ return true;}

    @Override
    public boolean isViewInteractable(){ return true;}

    @Override
    public boolean wantsViewInteraction() {return true;}

    @Override
    public boolean wantsCellInteraction() {return true;}

    @Override
    public boolean takeCellSpace(){ return true;}





}
