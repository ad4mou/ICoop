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

    /**
     * Creates a new FireWall in the specified area at the given position, with the specified orientation and activation logic.
     * The FireWall is created with a "fire_wall" sprite and is initially not activated.
     *
     * @param a       the area where the FireWall is located
     * @param o       the orientation of the FireWall
     * @param position the coordinates where the FireWall will be placed
     * @param active  the logic that determines whether the FireWall is active
     */
    public FireWall(Area a, Orientation o, DiscreteCoordinates position, Logic active) {
        super(a, o, position, active, "fire_wall", false);
    }


    /**
     * Handles the interaction between the FireWall and another interactable entity.
     * Delegates interaction logic to the {@code FireWallInteractionHandler}.
     *
     * @param other             the entity interacting with the FireWall
     * @param isCellInteraction {@code true} if the interaction is a cell-based interaction, {@code false} otherwise
     */
    public void interactWith(Interactable other, boolean isCellInteraction){
        other.acceptInteraction(handler, isCellInteraction);
    }


    /**
     * Interaction handler for the FireWall. This class defines how the FireWall interacts with different entities,
     * including damaging a player with fire damage.
     */
    private class FireWallInteractionHandler implements ICoopInteractionVisitor {

        /**
         * Handles interaction between the FireWall and a player. The player takes fire damage when they interact with the FireWall.
         *
         * @param other             the player interacting with the FireWall
         * @param isCellInteraction {@code true} if the interaction is cell-based, {@code false} otherwise
         */
        @Override
        public void interactWith( ICoopPlayer other, boolean isCellInteraction){
            other.takeAHit( Damage.FIRE,1);
        }
    }


    /**
     * Accepts an interaction from an area interaction visitor, delegating the interaction to the appropriate handler.
     *
     * @param v                  the interaction visitor handling the interaction
     * @param isCellInteraction  {@code true} if the interaction is cell-based, {@code false} otherwise
     */
    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction){
        if (v==null);
        else ((ICoopInteractionVisitor) v).interactWith (this, isCellInteraction );
    }




}
