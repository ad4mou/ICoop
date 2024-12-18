package ch.epfl.cs107.icoop.handler;

import ch.epfl.cs107.icoop.ICoopBehavior.ICoopCell;
import ch.epfl.cs107.icoop.actor.*;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;

/**
 * InteractionVisitor for the ICoop entities
 */

public interface ICoopInteractionVisitor extends AreaInteractionVisitor {
    /// Add Interaction method with all non Abstract Interactable

    /**
     * Interacts with another cooperative player.
     *
     * @param other            the other player.
     * @param isCellInteraction indicates whether the interaction occurs at the cell level.
     */
    default void interactWith(ICoopPlayer other, boolean isCellInteraction) {
    }

    /**
     * Interacts with a cooperative cell.
     *
     * @param other            the target cell.
     * @param isCellInteraction indicates whether the interaction occurs at the cell level.
     */
    default void interactWith(ICoopCell other, boolean isCellInteraction) {
    }

    /**
     * Interacts with a door.
     *
     * @param other            the target door.
     * @param isCellInteraction indicates whether the interaction occurs at the cell level.
     */
    default void interactWith(Door other, boolean isCellInteraction) {
    }

    /**
     * Interacts with a bomb.
     *
     * @param other            the target bomb.
     * @param isCellInteraction indicates whether the interaction occurs at the cell level.
     */
    default void interactWith(Bomb other, boolean isCellInteraction) {
    }

    /**
     * Interacts with a rock.
     *
     * @param other            the target rock.
     * @param isCellInteraction indicates whether the interaction occurs at the cell level.
     */
    default void interactWith(Rock other, boolean isCellInteraction) {}

    /**
     * Interacts with an obstacle.
     *
     * @param other            the target obstacle.
     * @param isCellInteraction indicates whether the interaction occurs at the cell level.
     */
    default void interactWith(Obstacle other, boolean isCellInteraction) {
    }

    /**
     * Interacts with a key.
     *
     * @param other            the target key.
     * @param isCellInteraction indicates whether the interaction occurs at the cell level.
     */
    default void interactWith(Key other, boolean isCellInteraction) {}

    /**
     * Interacts with an orb.
     *
     * @param other            the target orb.
     * @param isCellInteraction indicates whether the interaction occurs at the cell level.
     */
    default void interactWith(Orb other, boolean isCellInteraction){
    }

    /**
     * Interacts with an elemental wall.
     *
     * @param other            the target elemental wall.
     * @param isCellInteraction indicates whether the interaction occurs at the cell level.
     */
    default void interactWith(ElementalWall other, boolean isCellInteraction){
    }

    /**
     * Interacts with a heart.
     *
     * @param other            the target heart.
     * @param isCellInteraction indicates whether the interaction occurs at the cell level.
     */
    default void interactWith(Heart other, boolean isCellInteraction){}

    /**
     * Interacts with a pressure plate.
     *
     * @param other            the target pressure plate.
     * @param isCellInteraction indicates whether the interaction occurs at the cell level.
     */
    default void interactWith(PressurePlate other, boolean isCellInteraction){}

    /**
     * Interacts with an enemy.
     *
     * @param other            the target enemy.
     * @param isCellInteraction indicates whether the interaction occurs at the cell level.
     */
    default void interactWith(Foe other, boolean isCellInteraction){
    }

    /**
     * Interacts with a staff.
     *
     * @param other            the target staff.
     * @param isCellInteraction indicates whether the interaction occurs at the cell level.
     */
    default void interactWith(Staff other, boolean isCellInteraction){}

    /**
     * Interacts with a main door.
     *
     * @param other            the target main door.
     * @param isCellInteraction indicates whether the interaction occurs at the cell level.
     */
    default void interactWith(MainDoor other, boolean isCellInteraction){}

    /**
     * Interacts with a chest.
     *
     * @param other            the target chest.
     * @param isCellInteraction indicates whether the interaction occurs at the cell level.
     */
    default void interactWith(Chest other, boolean isCellInteraction){}

    /**
     * Interacts with a diamond.
     *
     * @param other            the target diamond.
     * @param isCellInteraction indicates whether the interaction occurs at the cell level.
     */
    default void interactWith(Diamond other, boolean isCellInteraction) {}

}