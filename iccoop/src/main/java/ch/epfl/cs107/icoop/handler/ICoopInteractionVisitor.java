package ch.epfl.cs107.icoop.handler;

import ch.epfl.cs107.icoop.ICoopBehavior.ICoopCell;
import ch.epfl.cs107.icoop.ICoopBehavior.ICoopCellType;
import ch.epfl.cs107.icoop.actor.*;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.area.AreaBehavior.Cell;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;

/**
 * InteractionVisitor for the ICoop entities
 */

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

    default void interactWith(Rocher other, boolean isCellInteraction) {
    }

    default void interactWith( Obstacle other, boolean isCellInteraction) {
    }

    default void interactWith( Key other, boolean isCellInteraction) {}

    default void interactWith( Orb other, boolean isCellInteraction){
    }

    default void interactWith( ElementalWall other, boolean isCellInteraction){
    }


    default void interactWith(Heart other, boolean isCellInteraction){}

    default void interactWith( PressurePlate other, boolean isCellInteraction){}

    default void interactWith(Foe other, boolean isCellInteraction){
    }

    default void interactWith( Staff other, boolean isCellInteraction){}

    default void interactWith( MainDoor other, boolean isCellInteraction){}
}
