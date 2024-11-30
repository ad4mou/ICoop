package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.play.areagame.actor.AreaEntity;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.signal.logic.Logic;

import java.util.List;

/*
 *	Author:      Adam
 */
public class Door extends AreaEntity{
    private String arrivalArea;
    private DiscreteCoordinates[] arrivalCoordinates;
    private Logic key;

    public Door(String arrivalArea, Logic key, DiscreteCoordinates[] arrivalCoordinates,
                Area belongingArea, DiscreteCoordinates mainCell) {

        super(belongingArea, Orientation.DOWN, mainCell);
        this.arrivalArea = arrivalArea;
        this.arrivalCoordinates = arrivalCoordinates;
        this.key = key;
    }

    //L'énoncé indique de faire un deuxième constructeur qui prend toutes le Cell qu'occupent la Door au moyen
    // d'une ellipse mais jsp cmt faire.


    public List<DiscreteCoordinates> getCurrentCells(){
        //Comment faire pour que ca retourne toutes les coordonnees occupées par la door ?
        //Temporairement :
        return getCurrentMainCellCoordinates().getNeighbours();
    }

    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction){
        //à remplir
    }

    public boolean isCellInteractable(){ return true;}

    public boolean isViewInteractable(){ return false;}

    public boolean takeCellSpace(){ return false;}


    void draw(){}

}
