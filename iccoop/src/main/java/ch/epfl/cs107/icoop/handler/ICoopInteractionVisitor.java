package ch.epfl.cs107.icoop.handler;

import ch.epfl.cs107.icoop.ICoopBehavior.ICoopCell;
import ch.epfl.cs107.icoop.ICoopBehavior.ICoopCellType;
import ch.epfl.cs107.icoop.actor.Door;
import ch.epfl.cs107.icoop.actor.Explosif;
import ch.epfl.cs107.icoop.actor.ICoopPlayer;
import ch.epfl.cs107.icoop.actor.Obstacle;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.area.AreaBehavior.Cell;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;

/**
 * InteractionVisitor for the ICoop entities
 */

//Rien à faire de plus ici
public interface ICoopInteractionVisitor extends AreaInteractionVisitor {
    /// Add Interaction method with all non Abstract Interactable

    default void interactWith(ICoopPlayer other, boolean isCellInteraction) {
    }

    default void interactWith(ICoopCell other, boolean isCellInteraction) {
    }

    default void interactWith(Door other, boolean isCellInteraction) {
    }

    default void interactWith(Explosif other, boolean isCellInteraction) {
    }

    default void interactWith(Obstacle other, boolean isCellInteraction) {
    }

}
