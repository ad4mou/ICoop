package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.actor.AreaEntity;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.RPGSprite;
import ch.epfl.cs107.play.engine.actor.Sprite;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.signal.logic.Logic;
import ch.epfl.cs107.play.window.Canvas;

import java.util.Collections;
import java.util.List;

/*
 *	Author:      Adam
 */
public class PressurePlate extends ICoopEntity implements Logic {
    private boolean pressed = false;
    private Sprite[] plateSprites;
    private int cooldown;

    /**
     * Creates a new PressurePlate at the given position in the specified area.
     *
     * @param a        The area the pressure plate belongs to (cannot be null).
     * @param position The position of the pressure plate in the area (cannot be null).
     */
    public PressurePlate(Area a, DiscreteCoordinates position) {
        super(a, Orientation.DOWN, position);
        plateSprites = RPGSprite.extractSprites ("GroundPlateOff", 1, 1, 1, this,
                Vector.ZERO, 256, 256);

    }

    /**
     * Returns whether the pressure plate is currently activated (pressed).
     *
     * @return {@code true} if the plate is pressed, {@code false} otherwise.
     */
    @Override
    public boolean isOn(){return pressed;}


    /**
     * Returns whether the pressure plate is currently deactivated (not pressed).
     *
     * @return {@code true} if the plate is not pressed, {@code false} otherwise.
     */
    @Override
    public boolean isOff(){return !pressed;}

    /**
     * Activates the pressure plate, setting it to the pressed state and starting
     * the cooldown before it is released.
     */
    public void activate(){
        pressed = true;
        cooldown = 2;
    }

    /**
     * Draws the pressure plate on the specified canvas.
     *
     * @param canvas The canvas on which to draw the pressure plate (cannot be null).
     */
    @Override
    public void draw(Canvas canvas) {
        plateSprites[0].draw(canvas);
    }

    /**
     * Updates the state of the pressure plate, decreasing the cooldown if the
     * plate is pressed. After the cooldown ends, the plate returns to its off state.
     *
     * @param deltaTime The time elapsed since the last update.
     */
    public void update(float deltaTime){
        if (pressed) {
            cooldown--;
            if (cooldown<=0) pressed = false;
        }
    }


    /**
     * Accepts an interaction from an {@link AreaInteractionVisitor}.
     * This method is used to handle interactions with the pressure plate.
     *
     * @param v                  The visitor interacting with the plate (cannot be null).
     * @param isCellInteraction A boolean indicating whether the interaction is cell-based.
     */
    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction){
        if (v==null);
        else ((ICoopInteractionVisitor) v).interactWith (this, isCellInteraction );
    }








}
