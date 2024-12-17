package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.Sprite;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.window.Canvas;

import java.util.Collections;
import java.util.List;

/*
 *	Author:      Adam
 */
public class Rock extends Obstacle{
    //Masking the super class sprite to avoid unnecessary getters and setters
    private Sprite sprite;
    private boolean isDestroyed = false;

    /**
     * Creates a new Rock object at the given coordinates in the specified area.
     *
     * @param area    The area where the rock will be placed (cannot be null).
     * @param coords  The coordinates of the rock within the area (cannot be null).
     */
    public Rock(Area area, DiscreteCoordinates coords){
        super(area, coords);
        sprite = new Sprite("rock.1", 1.f, 1.f, this);
    }

    /**
     * Updates the rock's state. If the rock is destroyed, it will leave the area.
     *
     * @param deltaTime The time elapsed since the last update.
     */
    public void update(float deltaTime){
        if (isDestroyed) leaveArea();
    }

    /**
     * Draws the rock's sprite on the canvas. If the rock is destroyed, it won't be drawn.
     *
     * @param canvas The canvas to draw the rock on (cannot be null).
     */
    @Override
    public void draw(Canvas canvas){
        if (!isDestroyed) sprite.draw(canvas);
    }


    /**
     * Accepts an interaction from a visitor. This method is used to handle interactions
     * between the rock and other entities in the game.
     *
     * @param v                The visitor interacting with the rock (cannot be null).
     * @param isCellInteraction A boolean indicating whether the interaction is cell-based.
     */
    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        ((ICoopInteractionVisitor)v).interactWith (this, isCellInteraction);
    }

    /**
     * Marks the rock as destroyed. Once destroyed, the rock will leave the area.
     */
    public void destroy() {isDestroyed = true;}



    /**
     * Returns whether the rock is interactable in the view.
     *
     * @return {@code true} since the rock can be interacted with in the view.
     */
    @Override
    public boolean isViewInteractable(){ return true;}
}






