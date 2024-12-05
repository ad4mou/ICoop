package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.icoop.icoop.area.ICoopArea;
import ch.epfl.cs107.play.areagame.actor.AreaEntity;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.signal.logic.Logic;

import java.util.ArrayList;
import java.util.List;

/*
 *	Author:      Adam
 */
public class Door extends AreaEntity {
    private final String arrivalArea;
    private final DiscreteCoordinates[] arrivalCoordinates;
    private Logic key;
    private final ArrayList<DiscreteCoordinates> extraCells = new ArrayList<>();

    public Door(String arrivalArea, Logic key, DiscreteCoordinates[] arrivalCoordinates,
                Area belongingArea, DiscreteCoordinates mainCell) {
        super(belongingArea, Orientation.DOWN, mainCell);
        this.arrivalArea = arrivalArea;
        this.arrivalCoordinates = arrivalCoordinates;
        this.key = key;
    }

    public Door(String arrivalArea, Logic key, DiscreteCoordinates[] arrivalCoordinates,
                Area belongingArea, DiscreteCoordinates mainCell, DiscreteCoordinates ... extraCells) {
        this(arrivalArea, key, arrivalCoordinates, belongingArea,mainCell);
        for (DiscreteCoordinates c : extraCells) {
            this.extraCells.add(c);
        }

    }

    public void enterArea(Area area, DiscreteCoordinates position) {
        area.registerActor(this);
        setCurrentPosition(position.toVector());
    }

    @Override
    public List<DiscreteCoordinates> getCurrentCells(){
        ArrayList<DiscreteCoordinates> currentCells = new ArrayList<>();
        currentCells.add(getCurrentMainCellCoordinates());
        if (extraCells != null) {
            currentCells.addAll(extraCells);
        }
        return currentCells;
    }

    /**
     * @return the Area that the Door leads to
     */
    public String getArrivalArea(){ return arrivalArea;}

    /**
     *
     * @param element: True for Blue Player and False for Red Player
     * @return the ArrivalCoordinates of the player in the destination Area
     */
    public DiscreteCoordinates getArrivalCoordinates(boolean element) {
        if (element) {
            return arrivalCoordinates[1];
        } else {
            return arrivalCoordinates[0];
        }
    }

    /**
     * @return True if the Door is Open and False if it is Closed.
     */
    public boolean isOn() {
        return key.isOn();
    }

    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction){
        if (v==null);
        else ((ICoopInteractionVisitor) v).interactWith(this, isCellInteraction);
    }

    @Override
    public boolean isCellInteractable(){ return true;}

    @Override
    public boolean isViewInteractable(){ return false;}

    @Override
    public boolean takeCellSpace(){ return false;}


}
