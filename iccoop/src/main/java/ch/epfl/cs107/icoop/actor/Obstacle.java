package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.play.areagame.actor.AreaEntity;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.OrientedAnimation;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.window.Canvas;

import java.util.List;
// ODnc j ai avanve masi j ai quelque soucis : au  niverau de l animation avec anchor ... donc si tu peux regarder.
public class Obstacle extends AreaEntity {
    private boolean isDestroyed;
    private int animationDuration;
    String spriteName;
    boolean destructible;
    private OrientedAnimation animation;


    public Obstacle(Area area, Orientation orientation, DiscreteCoordinates coords, String spriteName, boolean Destructible) {
        super(area, orientation, coords);
        final Vector anchor = new Vector (0 , 0) ;
        this.isDestroyed = false;
        this.spriteName = spriteName;
        this.destructible = Destructible;
        AnimationDuration();
        animation = new OrientedAnimation(spriteName, animationDuration,  this, anchor );
    }

    @Override
    public List<DiscreteCoordinates> getCurrentCells() {
        return List.of();
    }
    public void AnimationDuration() {
        if (isDestroyed=false) animationDuration = 100000;
        else animationDuration = 0;
    }

    @Override
    public boolean takeCellSpace() {
        return false;
    }

    @Override
    public boolean isCellInteractable() {
        return true;
    }

    @Override
    public boolean isViewInteractable() {
        return true;
    }

    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
    }


    @Override
    public void draw(Canvas canvas) {
        if (!isDestroyed) {
            animation.draw(canvas);
        }
    }
    public void destroy() {
        if (destructible) {
            isDestroyed = true;
        }
    }
}
