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

    /**
     * Constructs a new Key object with the specified area, position, and element type.
     * The element flag determines whether the key is blue (true) or red (false).
     *
     * @param area The area in which the key exists.
     * @param position The position of the key within the area.
     * @param element The element type of the key. If true, the key is blue, otherwise, it is red.
     */
    public Key(Area area, DiscreteCoordinates position, boolean element) {
        super(area, position, element);
        if (element) sprite = new Sprite ("icoop/key_blue", 0.6f, 0.6f, this );
        else sprite =new Sprite ("icoop/key_red", 0.6f, 0.6f, this );

    }


    /**
     * Draws the key's sprite on the specified canvas.
     *
     * @param canvas The canvas on which the key's sprite will be drawn.
     */
    public void draw(Canvas canvas) {sprite.draw(canvas);}

    /**
     * Accepts interaction from an {@link AreaInteractionVisitor} and delegates the interaction to the
     * appropriate method in the {@link ICoopInteractionVisitor}.
     *
     * @param v The visitor that is interacting with the key.
     * @param isCellInteraction Whether the interaction is happening within the same cell.
     */
    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction){
        if (v==null);
        else ((ICoopInteractionVisitor) v).interactWith (this, isCellInteraction );
    }
}
