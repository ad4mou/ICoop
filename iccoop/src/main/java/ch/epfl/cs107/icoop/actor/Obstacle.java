package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.actor.AreaEntity;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.OrientedAnimation;
import ch.epfl.cs107.play.engine.actor.Sprite;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.window.Canvas;

import java.util.Collections;
import java.util.List;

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
     * Creates a new obstacle at the specified coordinates with a specific type of sprite.
     * If `type` is true, a shadow sprite is used; otherwise, a default rock sprite is used.
     *
     * @param area The area the obstacle belongs to (cannot be null).
     * @param coords The coordinates where the obstacle will be placed (cannot be null).
     * @param type The type of obstacle (true for shadow, false for default rock sprite).
     */
    public Obstacle(Area area, DiscreteCoordinates coords, boolean type) {
        this(area, coords);
        if (type) sprite = new Sprite("shadow", 1.f, 1.f, this);

    }

    /**
     * Determines whether the obstacle occupies a cell in the area.
     *
     * @return true, indicating that the obstacle occupies the cell.
     */
    @Override
    public boolean takeCellSpace() {return true;}

    /**
     * Accepts an interaction from an {@link AreaInteractionVisitor}. The interaction can be triggered
     * when another entity interacts with the obstacle.
     *
     * @param v The visitor that is interacting with this obstacle (cannot be null).
     * @param isCellInteraction A boolean indicating whether the interaction is with the cell.
     */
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


