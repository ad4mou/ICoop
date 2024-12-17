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

    /**
     * Constructs a new WaterWall object.
     * The water wall is placed in the specified area at the given position with a defined orientation and logic for activation.
     *
     * @param a        The area where the water wall will be placed (cannot be null).
     * @param o        The orientation of the water wall (cannot be null).
     * @param position The position where the water wall will be placed (cannot be null).
     * @param active   The logic that determines whether the water wall is active (cannot be null).
     */
    public WaterWall(Area a, Orientation o, DiscreteCoordinates position, Logic active) {
        super(a, o, position, active, "water_wall", true);
    }

    /**
     * Interacts with another interactable object.
     * This method delegates the interaction to the appropriate interaction handler.
     *
     * @param other                The other interactable object (cannot be null).
     * @param isCellInteraction    Whether the interaction is happening in the cell (true) or in the view (false).
     */
    public void interactWith(Interactable other, boolean isCellInteraction) {
        other.acceptInteraction(handler, isCellInteraction);
    }


    /**
     * Handles interactions between the water wall and the player.
     * When the player interacts with the water wall, they take water damage.
     */
    private class WaterWallInteractionHandler implements ICoopInteractionVisitor {
        /**
         * When the water wall interacts with the player, the player takes water damage.
         *
         * @param other                The player who is interacting with the water wall (cannot be null).
         * @param isCellInteraction    Whether the interaction is in the cell or view (not used in this implementation).
         */
        @Override
        public void interactWith(ICoopPlayer other, boolean isCellInteraction) {
            other.takeAHit( Damage.WATER,1);
        }
    }

    /**
     * Accepts an interaction from the given visitor.
     * This method delegates the interaction to the appropriate interaction handler.
     *
     * @param v                     The visitor responsible for handling the interaction (cannot be null).
     * @param isCellInteraction     Whether the interaction is happening in the cell (true) or in the view (false).
     */
    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction){
        if (v==null);
        else ((ICoopInteractionVisitor) v).interactWith (this, isCellInteraction );
    }
}