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

    public Teleporter(String arrivalArea, Logic key, DiscreteCoordinates[] arrivalCoordinates,
                      Area belongingArea, DiscreteCoordinates mainCell, DiscreteCoordinates ... extraCells) {
        super(arrivalArea, key, arrivalCoordinates, belongingArea, mainCell, extraCells);
        sprite = new RPGSprite ("shadow", 1, 1, this, new RegionOfInterest(0,0,32, 32));
    }

    public void draw(Canvas canvas) {
        if (isOn()) sprite.draw(canvas);
    }
}
