package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.DialogHandler;
import ch.epfl.cs107.icoop.ICoop;
import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.Sprite;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.window.Canvas;

/*
 *	Author:      Adam
 */
public class Diamond extends ICoopCollectable{
    private Sprite sprite;
    private DialogHandler ICoop;

    public Diamond(Area area, DiscreteCoordinates position, DialogHandler ICoop){
        super(area, position);
        sprite = new Sprite("Diamond", 2, 2, this);
        sprite.setAnchor( new Vector(-0.5f,-0.5f));
        this.ICoop = ICoop;
    }

    public void draw(Canvas canvas){sprite.draw(canvas);}

    public void publish(){ ICoop.publish("end");}

    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        if (v == null) ;
        else ((ICoopInteractionVisitor) v).interactWith(this, isCellInteraction);
    }



}
