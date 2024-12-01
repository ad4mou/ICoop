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
    private String arrivalArea;
    private DiscreteCoordinates[] arrivalCoordinates;
    private Logic key;
    private ArrayList<DiscreteCoordinates> extraCells = new ArrayList<>();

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

    public Area getBelongingArea() {return getOwnerArea();}




    public List<DiscreteCoordinates> getCurrentCells(){
        ArrayList<DiscreteCoordinates> currentCells = new ArrayList<>();
        currentCells.add(getCurrentMainCellCoordinates());
        if (extraCells != null) {
            currentCells.addAll(extraCells);
        }
        return currentCells;
    }

    public String getArrivalArea(){ return arrivalArea;}

    public DiscreteCoordinates getArrivalCoordinates(boolean element) {
        if (element) {
            return arrivalCoordinates[1];
        } else {
            return arrivalCoordinates[0];
        }
    }



    public boolean isOn() {
        return key.isOn();
    }


    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction){
        if (v==null);
        else ((ICoopInteractionVisitor) v).interactWith(this, isCellInteraction);
    }


    public boolean isCellInteractable(){ return true;}

    public boolean isViewInteractable(){ return false;}

    public boolean takeCellSpace(){ return false;}


    void draw(){}

}
