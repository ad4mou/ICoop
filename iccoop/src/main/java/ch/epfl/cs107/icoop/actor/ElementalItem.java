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

    public ElementalItem(Area area, Orientation orientation, DiscreteCoordinates position, boolean element){
        super(area, orientation, position);
        this.element = element;
    }

    public boolean element(){return element;}

    @Override
    public boolean isOn(){
        if (isCollected()) return true;
        else return false;
    }

    @Override
    public boolean isOff(){
        if (isCollected()) return false;
        else return true;
    }

}
