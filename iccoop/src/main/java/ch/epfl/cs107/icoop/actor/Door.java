package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.icoop.icoop.area.ICoopArea;
import ch.epfl.cs107.play.areagame.actor.AreaEntity;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.signal.logic.Logic;

import java.util.ArrayList;
import java.util.List;

/*
 *	Author:      Adam
 */
public class Door extends AreaEntity implements ICoopInteractionVisitor {
    private String arrivalArea;
    private DiscreteCoordinates[] arrivalCoordinates;
    private Logic key;
    private List<DiscreteCoordinates> extraCells;

    public Door(String arrivalArea, Logic key, DiscreteCoordinates[] arrivalCoordinates,
                Area belongingArea, DiscreteCoordinates mainCell) {

        super(belongingArea, Orientation.DOWN, mainCell);
        this.arrivalArea = arrivalArea;
        this.arrivalCoordinates = arrivalCoordinates;
        this.key = key;
    }
    public Door(String arrivalArea, Logic key, DiscreteCoordinates[] arrivalCoordinates,
                Area belongingArea, DiscreteCoordinates mainCell, List<DiscreteCoordinates> extraCells) {

        this(arrivalArea, key, arrivalCoordinates, belongingArea,mainCell);
        this.extraCells = extraCells;
    }



    public List<DiscreteCoordinates> getCurrentCells(){
        List<DiscreteCoordinates> currentCells = new ArrayList<>();
        currentCells.add(getCurrentMainCellCoordinates());
        if (extraCells != null) {
            currentCells.addAll(extraCells);
        }
        return currentCells;
    }

    public String getArrivalArea(){ return arrivalArea;}

    public DiscreteCoordinates getArrivalCoordinates(){ return arrivalCoordinates[0];}


    public boolean isOn() {
        return key.isOn();
    }
    public Area getArea(String areaName) {
        return null; //J y arrive pas. J arrive pas a transorme le arrival area en un area
    }


    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction){
        ((ICoopInteractionVisitor) v).interactWith(this, isCellInteraction);
    }

    public boolean isCellInteractable(){ return true;}

    public boolean isViewInteractable(){ return false;}

    public boolean takeCellSpace(){ return false;}


    void draw(){}

}
