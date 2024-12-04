package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.ICoopBehavior;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.engine.actor.OrientedAnimation;
import ch.epfl.cs107.play.engine.actor.Sprite;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.window.Canvas;

import static ch.epfl.cs107.icoop.ICoopBehavior.ICoopCellType.ROCHER;

/*
 *	Author:      Adam
 */
public class Rocher extends Obstacle{


    private boolean destructible = true;
    private Sprite sprite = new Sprite("rock.1", 1.f, 1.f, this);

    public Rocher(Area area, Orientation orientation, DiscreteCoordinates coords){
        super(area, orientation, coords);
    }

    public void draw(Canvas canvas){

        if (isDestroyed()){}
        else sprite.draw(canvas);
    }
    @Override
    public boolean takeCellSpace() {
        return true; // Rocks take up cell space
    }




}






