package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.engine.actor.OrientedAnimation;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.window.Canvas;

/*
 *	Author:      Adam
 */
public class Rocher extends Obstacle{

    private boolean isDestroyed = false;
    private int animationDuration;
    private boolean destructible;
    private OrientedAnimation animation;

    public Rocher(Area area, Orientation orientation, DiscreteCoordinates coords, String spriteName, boolean Destructible){
        super(area, orientation, coords, spriteName);
        this.destructible = Destructible;
        AnimationDuration();
        final Vector anchor = new Vector (0 , 0) ;
        animation = new OrientedAnimation(spriteName, animationDuration,  this, anchor );
    }
    public void AnimationDuration() {
        if (isDestroyed) animationDuration = 100000;
        else animationDuration = 0;
    }
    @Override
    public void draw(Canvas canvas) {
        if (!isDestroyed) {
            super.draw(canvas);
            animation.draw(canvas);
        }
    }
    public void destroy() {
        if (destructible) {
            isDestroyed = true;
        }
    }

}
