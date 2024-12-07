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
public class WaterWall extends ElementalWall {
    private WaterWallInteractionHandler handler = new WaterWallInteractionHandler();

    public WaterWall(Area a, Orientation o, DiscreteCoordinates position, Logic active) {
        super(a, o, position, active, "water_wall", true);
    }

    public void interactWith(Interactable other, boolean isCellInteraction) {
        other.acceptInteraction(handler, isCellInteraction);
    }


    private class WaterWallInteractionHandler implements ICoopInteractionVisitor {
        @Override
        public void interactWith(ICoopPlayer other, boolean isCellInteraction) {
            other.takeAHit(1, Damage.WATER);
        }
    }

    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction){
        if (v==null);
        else ((ICoopInteractionVisitor) v).interactWith (this, isCellInteraction );
    }
}