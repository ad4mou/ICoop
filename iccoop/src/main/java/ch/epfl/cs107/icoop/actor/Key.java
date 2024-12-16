package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.actor.AreaEntity;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.Sprite;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.signal.logic.Logic;
import ch.epfl.cs107.play.window.Canvas;


/*
 *	Author:      Adam
 */
public class Key extends ElementalItem {
    private Sprite sprite;

    public Key(Area area, DiscreteCoordinates position, boolean element) {
        super(area, Orientation.DOWN, position, element);
        if (element) sprite = new Sprite ("icoop/key_blue", 0.6f, 0.6f, this );
        else sprite =new Sprite ("icoop/key_red", 0.6f, 0.6f, this );

    }


    public void draw(Canvas canvas) {sprite.draw(canvas);}

    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction){
        if (v==null);
        else ((ICoopInteractionVisitor) v).interactWith (this, isCellInteraction );
    }
}
