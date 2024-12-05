package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.ICoopBehavior;
import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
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

    private final Sprite sprite = new Sprite("rock.1", 1.f, 1.f, this);
    private boolean isDestroyed = false;
    private boolean hasLeftArea = false;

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

    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        ((ICoopInteractionVisitor)v).interactWith (this, isCellInteraction);
    }

    public void destroy() {isDestroyed = true;}


    public boolean isDestroyed() { return isDestroyed;}

    public void leaveArea() {
        if (!hasLeftArea) {
            if (getOwnerArea() != null) {
                getOwnerArea().unregisterActor(this); // Unregister the actor
                setOwnerArea(null); // Clear the reference to the owner area
            }
            hasLeftArea = true;
        }
    }
}






