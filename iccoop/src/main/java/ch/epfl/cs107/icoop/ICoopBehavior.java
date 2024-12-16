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
                //pour trouver les coords des Doors, a retirer
                //if (color == ICoopCellType.DOOR) System.out.println(x+" "+y);
                if (color == ICoopCellType.ROCHER) rockCoords.add(new DiscreteCoordinates(x, y));
                else if (color == ICoopCellType.OBSTACLE) obstaclesCoords.add(new DiscreteCoordinates(x, y));
            }
        }
    }

    public void createObstacles(ICoopArea area){
        for (DiscreteCoordinates rockCoord : rockCoords) {
            area.addActor(new Rock(area, rockCoord));
        }
        for (DiscreteCoordinates obstacleCoord : obstaclesCoords) {
            area.addActor(new Obstacle(area, obstacleCoord));

        }
    }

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

        ICoopCellType(int type, boolean canWalk, boolean canFly) {
            this.type = type;
            this.canWalk = canWalk;
            this.canFly = canFly;
        }

        public static ICoopCellType toType(int type) {
            for (ICoopCellType ict : ICoopCellType.values()) {
                if (ict.type == type)
                    return ict;
            }
            return NULL;
        }

    }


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

        @Override
        protected boolean canLeave(Interactable entity) {
            return true;
        }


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

        @Override
        public boolean takeCellSpace() {
            return !(type.canWalk);
        }


        @Override
        public boolean isCellInteractable() {
            return true;
        }

        @Override
        public boolean isViewInteractable() {
            return false;
        }

        @Override
        public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction){
            if (v == null){}
            else {
                ((ICoopInteractionVisitor) v).interactWith(this, isCellInteraction);
            }
        }

    }
}





