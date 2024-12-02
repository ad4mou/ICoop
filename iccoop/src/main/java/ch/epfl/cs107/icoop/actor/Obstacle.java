package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.play.areagame.actor.AreaEntity;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.OrientedAnimation;
import ch.epfl.cs107.play.engine.actor.Sprite;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.window.Canvas;

import java.util.List;
// ODnc j ai avanve masi j ai quelque soucis : au  niverau de l animation avec anchor ... donc si tu peux regarder.

public class Obstacle extends AreaEntity {

    private Sprite sprite = new Sprite("rock.2", 1.f, 1.f, this);
    private boolean destructible = false;
    private boolean isDestroyed = false;;


    public Obstacle(Area area, Orientation orientation, DiscreteCoordinates coords) {
        super(area, orientation, coords);
    }

    public void enterArea(Area area, DiscreteCoordinates position) {
        area.registerActor(this);
        setOwnerArea(area);
        setCurrentPosition(position.toVector());
    }
    public void leaveArea() {
        getOwnerArea().unregisterActor(this);
    }

    @Override
    public List<DiscreteCoordinates> getCurrentCells() {
        return List.of();
    }

    public boolean getDestructible() { return destructible; }

    public boolean isDestroyed() { return isDestroyed;}

    public boolean setIsDestroyed(boolean isDestroyed) { return this.isDestroyed = isDestroyed;}

    @Override
    public boolean takeCellSpace() {
        return true;
    }

    public void destroy() {
        if (destructible) {
            isDestroyed = true;
        }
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
        sprite.draw(canvas);
    }
}


