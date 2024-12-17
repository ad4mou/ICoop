package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.engine.actor.RPGSprite;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.RegionOfInterest;
import ch.epfl.cs107.play.signal.logic.Logic;
import ch.epfl.cs107.play.window.Canvas;

/*
 *	Author:      Adam
 */
public class Teleporter extends Door{
    private RPGSprite sprite;

    /**
     * Constructs a new Teleporter object. This teleporter will transport the player to the specified arrival area and coordinates.
     *
     * @param arrivalArea       The name of the area the player will be teleported to (cannot be null).
     * @param key               The logic that determines when the teleporter can be used (cannot be null).
     * @param arrivalCoordinates The coordinates where the player will appear after teleporting (cannot be null).
     * @param belongingArea     The area to which the teleporter belongs (cannot be null).
     * @param mainCell          The main cell in the area where the teleporter is located (cannot be null).
     * @param extraCells        Additional cells occupied by the teleporter (can be empty).
     */
    public Teleporter(String arrivalArea, Logic key, DiscreteCoordinates[] arrivalCoordinates,
                      Area belongingArea, DiscreteCoordinates mainCell, DiscreteCoordinates ... extraCells) {
        super(arrivalArea, key, arrivalCoordinates, belongingArea, mainCell, extraCells);
        sprite = new RPGSprite ("shadow", 1, 1, this, new RegionOfInterest(0,0,32, 32));
    }

    /**
     * Draws the teleporter sprite on the canvas.
     * The teleporter is only drawn if it is currently active (i.e., the teleporter is "on").
     *
     * @param canvas The canvas to draw the sprite on (cannot be null).
     */
    public void draw(Canvas canvas) {
        if (isOn()) sprite.draw(canvas);
    }
}
