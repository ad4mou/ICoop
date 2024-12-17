package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.signal.logic.Logic;

/*
 *	Author:      Adam
 */
public abstract class ElementalItem extends ICoopCollectable implements ElementalEntity, Logic {
    private boolean element;

    /**
     * Constructs a new ElementalItem with specified area, position, and elemental state.
     *
     * @param area     the area where the item is located
     * @param position the position of the item in the area
     * @param element  the elemental state of the item (true if the item has an element, false otherwise)
     */
    public ElementalItem(Area area, DiscreteCoordinates position, boolean element){
        super(area, position);
        this.element = element;
    }

    /**
     * Returns the elemental state of the item.
     *
     * @return true if the item has an element, false otherwise
     */
    public boolean element(){return element;}

    /**
     * Checks if the item is in the "on" state, meaning it has been collected.
     *
     * @return true if the item is collected (on), false otherwise
     */
    @Override
    public boolean isOn(){
        if (isCollected()) return true;
        else return false;
    }

    /**
     * Checks if the item is in the "off" state, meaning it has not been collected.
     *
     * @return true if the item is not collected (off), false otherwise
     */
    @Override
    public boolean isOff(){
        if (isCollected()) return false;
        else return true;
    }

}
