package ch.epfl.cs107.icoop;

import ch.epfl.cs107.icoop.actor.*;
import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.icoop.icoop.area.ICoopArea;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.area.AreaBehavior;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.Actor;
import ch.epfl.cs107.play.engine.actor.Entity;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.window.Window;

import java.util.ArrayList;
import java.util.List;

/*
 *	Author:      Adam
 */
public class ICoopBehavior extends AreaBehavior {
    private final List<DiscreteCoordinates> rockCoords = new ArrayList<>();
    private final List<DiscreteCoordinates> obstaclesCoords = new ArrayList<>();
    /**
     * Default ICoopBehavior Constructor
     *
     * @param window (Window), not null
     * @param name   (String): Name of the Behavior, not null
     */
    public ICoopBehavior(Window window, String name) {
        super(window, name);
        int height = getHeight();
        int width = getWidth();
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                ICoopCellType color = ICoopCellType.toType(getRGB(height - 1 - y, x));
                setCell(x, y, new ICoopCell(x, y, color));
                if (color == ICoopCellType.ROCHER) rockCoords.add(new DiscreteCoordinates(x, y));
                else if (color == ICoopCellType.OBSTACLE) obstaclesCoords.add(new DiscreteCoordinates(x, y));
            }
        }
    }

    /**
     * Creates obstacles in the specified area using the coordinates of rocks and obstacles.
     * This method adds rocks and obstacles as actors in the given ICoopArea.
     *
     * @param area The area where the obstacles will be placed.
     */
    public void createObstacles(ICoopArea area){
        for (DiscreteCoordinates rockCoord : rockCoords) {
            area.addActor(new Rock(area, rockCoord));
        }
        for (DiscreteCoordinates obstacleCoord : obstaclesCoords) {
            area.addActor(new Obstacle(area, obstacleCoord));

        }
    }

    /**
     * Enum representing different cell types in the ICoop behavior.
     * Each cell type has properties that dictate whether it is walkable or impassable.
     */
    public enum ICoopCellType {

        NULL (0 , false , false ) ,
        WALL ( -16777216 , false , false ) ,
        IMPASSABLE ( -8750470 , false , true ) ,
        INTERACT ( -256 , true , true ) ,
        DOOR ( -195580 , true , true ) ,
        WALKABLE ( -1 , true , true ) ,
        ROCHER ( -16777204 , true , true ) ,
        OBSTACLE ( -16723187 , true , true );

        final int type;
        final boolean canWalk;
        final boolean canFly;

        /**
         * Constructor for ICoopCellType enum.
         *
         * @param type The RGB value representing the cell type.
         * @param canWalk Whether the cell is walkable.
         * @param canFly Whether the cell can be flown over.
         */
        ICoopCellType(int type, boolean canWalk, boolean canFly) {
            this.type = type;
            this.canWalk = canWalk;
            this.canFly = canFly;
        }

        /**
         * Converts an RGB value to a corresponding ICoopCellType.
         *
         * @param type The RGB value representing the cell.
         * @return The corresponding ICoopCellType.
         */
        public static ICoopCellType toType(int type) {
            for (ICoopCellType ict : ICoopCellType.values()) {
                if (ict.type == type)
                    return ict;
            }
            return NULL;
        }

    }


    /**
     * Represents a single cell in the ICoop behavior. Each cell has a type defined by the ICoopCellType enum
     * and determines whether an entity can enter, leave, or interact with the cell.
     */
    public class ICoopCell extends Cell {
        /// Type of the cell following the enum
        private final ICoopCellType type;

        /**
         * Default ICoopCell Constructor
         * @param x    (int): x coordinate of the cell
         * @param y    (int): y coordinate of the cell
         * @param type (ICoopCellType), not null
         */
        public ICoopCell(int x, int y, ICoopCellType type) {
            super(x, y);
            this.type = type;
        }

        /**
         * Determines if an entity can leave the cell. In this implementation, all entities can leave the cell.
         *
         * @param entity The entity attempting to leave the cell.
         * @return true if the entity can leave the cell, false otherwise.
         */
        @Override
        protected boolean canLeave(Interactable entity) {
            return true;
        }


        /**
         * Determines if an entity can enter the cell. The cell can be entered if it is not blocked by walls or obstacles.
         * Special checks are performed for specific entity types, such as elemental entities.
         *
         * @param entity The entity attempting to enter the cell.
         * @return true if the entity can enter the cell, false otherwise.
         */
        @Override
        protected boolean canEnter(Interactable entity) {

            if (entity instanceof Unstoppable) return true;
            else {
                if (takeCellSpace()) return false;

                // Check if there is an actor that cannot be walked on in the cell.
                for (Interactable interactable : entities) {
                    if ((entity instanceof ElementalEntity) && (interactable instanceof ElementalEntity)) {
                        if (((ElementalEntity) entity).element() == ((ElementalEntity) interactable).element()) {
                            if (interactable instanceof ElementalWall)
                                return true;
                        }
                        else if (interactable.takeCellSpace()) {
                            return false;
                        }

                    }
                    else if (interactable.takeCellSpace()) {
                        return false;
                    }
                }
                return true;
            }
        }

        /**
         * Determines if the cell occupies space in the grid (i.e., if it is blocked).
         *
         * @return true if the cell is impassable, false otherwise.
         */
        @Override
        public boolean takeCellSpace() {
            return !(type.canWalk);
        }


        /**
         * Determines if the cell can be interacted with in the context of the area.
         *
         * @return true if the cell is interactable, false otherwise.
         */
        @Override
        public boolean isCellInteractable() {
            return true;
        }

        /**
         * Determines if the cell is interactable in terms of viewing.
         *
         * @return false because the cell is not view interactable.
         */
        @Override
        public boolean isViewInteractable() {
            return false;
        }

        /**
         * Accepts interaction from an AreaInteractionVisitor.
         *
         * @param v The interaction visitor.
         * @param isCellInteraction Whether the interaction is with the cell itself.
         */
        @Override
        public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction){
            if (v == null){}
            else {
                ((ICoopInteractionVisitor) v).interactWith(this, isCellInteraction);
            }
        }

    }
}





