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

    Sprite sprite;



    public Obstacle(Area area, Orientation orientation, DiscreteCoordinates coords, String spriteName) {
        super(area, orientation, coords);
        sprite = new Sprite(spriteName, 1.f, 1.f, this);

    }

    @Override
    public List<DiscreteCoordinates> getCurrentCells() {
        return List.of();
    }


    @Override
    public boolean takeCellSpace() {
        return true;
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


