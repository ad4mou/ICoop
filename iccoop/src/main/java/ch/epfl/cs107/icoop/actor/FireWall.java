package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.signal.logic.Logic;

import java.util.Collections;
import java.util.List;

/*
 *	Author:      Adam
 */
public class FireWall extends ElementalWall{
    private FireWallInteractionHandler handler = new FireWallInteractionHandler();
    private boolean hasLeftArea = false;

    public FireWall(Area a, Orientation o, DiscreteCoordinates position, Logic active) {
        super(a, o, position, active, "fire_wall", false);
    }

    public void interactWith(Interactable other, boolean isCellInteraction){
        other.acceptInteraction(handler, isCellInteraction);
    }


    private class FireWallInteractionHandler implements ICoopInteractionVisitor {
        @Override
        public void interactWith( ICoopPlayer other, boolean isCellInteraction){
            other.takeAHit(1, Damage.FIRE);
        }
    }

    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction){
        if (v==null);
        else ((ICoopInteractionVisitor) v).interactWith (this, isCellInteraction );
    }

    @Override
    public boolean element() {
        return super.element();
    }

    @Override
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




}
