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

    /**
     * Creates a new Diamond at the specified position in the area.
     *
     * @param area     the area where the Diamond is located
     * @param position the position of the Diamond in the area
     * @param ICoop    the dialog handler used for publishing events
     */
    public Diamond(Area area, DiscreteCoordinates position, DialogHandler ICoop){
        super(area, position);
        sprite = new Sprite("Diamond", 2, 2, this);
        sprite.setAnchor( new Vector(-0.5f,-0.5f));
        this.ICoop = ICoop;
    }

    /**
     * Draws the Diamond's sprite on the canvas.
     *
     * @param canvas the canvas on which the Diamond is drawn
     */
    public void draw(Canvas canvas){sprite.draw(canvas);}

    /**
     * Publishes an "end" message using the associated dialog handler.
     * Typically used to signal the end of a game or interaction.
     */
    public void publish(){ ICoop.publish("end");}

    /**
     * Accepts interactions from visitors. Interprets the visitor as an {@code ICoopInteractionVisitor}.
     *
     * @param v                the visitor interacting with the Diamond
     * @param isCellInteraction {@code true} if the interaction is cell-based, {@code false} otherwise
     */
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        if (v == null) ;
        else ((ICoopInteractionVisitor) v).interactWith(this, isCellInteraction);
    }



}
