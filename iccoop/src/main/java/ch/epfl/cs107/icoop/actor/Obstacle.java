package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.Sprite;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.window.Canvas;





public class Obstacle extends ICoopEntity {
    private Sprite sprite;


    /**
     * Creates a new obstacle at the specified coordinates with the default sprite.
     *
     * @param area The area the obstacle belongs to (cannot be null).
     * @param coords The coordinates where the obstacle will be placed (cannot be null).
     */
    public Obstacle(Area area, DiscreteCoordinates coords) {
        super(area, Orientation.DOWN, coords);
        sprite  = new Sprite("rock.2", 1.f, 1.f, this);
    }

    /**
     * @return true, indicating that the obstacle takes the cell's space meaning that another entity cannot enter that cell
     */
    @Override
    public boolean takeCellSpace() {return true;}


    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction){
        if (v==null);
        else ((ICoopInteractionVisitor) v).interactWith (this, isCellInteraction );
    }

    /**
     * Draws the obstacle's sprite on the given canvas. This method is used to render
     * the obstacle visually in the game.
     *
     * @param canvas The canvas to draw the sprite on (cannot be null).
     */
    @Override
    public void draw(Canvas canvas) {
        sprite.draw(canvas);
    }
}


