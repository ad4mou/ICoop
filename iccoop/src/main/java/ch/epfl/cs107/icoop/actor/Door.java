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
public class Door extends ICoopEntity {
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

    /**
     * @return True if the Door is Closed and False if it is Open.
     */
    public boolean isOff(){ return key.isOff();}

    /**
     * Accepts interactions from visitors. If the visitor is an {@code ICoopInteractionVisitor},
     * it processes the interaction with the current Diamond instance.
     *
     * @param v                the visitor interacting with this Diamond
     * @param isCellInteraction true if the interaction is cell-based,false otherwise
     */
    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction){
        if (v==null);
        else ((ICoopInteractionVisitor) v).interactWith(this, isCellInteraction);
    }



}
