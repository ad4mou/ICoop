package ch.epfl.cs107.icoop.icoop.area;

import ch.epfl.cs107.icoop.DialogHandler;
import ch.epfl.cs107.icoop.actor.*;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.Vector;

/*
 *	Author:      Adam
 */
public class Sanctum extends ICoopArea {
    private DialogHandler ICoop;
    private  Diamond diamond;

    public Sanctum(DialogHandler ICoop) {
        super();
        this.ICoop = ICoop;
    }
    @Override
    protected void createArea() {
        createObjects();
        super.createArea();

    }

    public String getTitle() {
        return "Sanctum";
    }

    /**
     * this method is overridden so that the effect of adjusting the camera is not done since this area is small
     */
    @Override
    public void  setCameraScaleFactor(ICoopPlayer positionPlayerA, ICoopPlayer positionPlayerB) {}

    @Override
    public DiscreteCoordinates getPlayerSpawnPosition(boolean element) {
        if (element) return new DiscreteCoordinates(7, 1);
        else return new DiscreteCoordinates(8, 1);
    }
    @Override
    public Diamond getDiamonds(){return diamond;}
    /**
     * Creates all the Actors for this Area
     */
    private void createObjects() {
        addActor(new Boss(this, new DiscreteCoordinates(7,10), ICoop));

        addActor(new HellSkull(this, Orientation.DOWN, new DiscreteCoordinates(0,13)));
        addActor(new HellSkull(this, Orientation.DOWN, new DiscreteCoordinates(15,13)));
        //Maybe add them boss is at half
        //addActor(new HellSkull(this, Orientation.RIGHT, new DiscreteCoordinates(0,2)));
        //addActor(new HellSkull(this, Orientation.DOWN, new DiscreteCoordinates(0,2)));
        for(int i = 0; i < 13; i+=2){
            addActor(new Heart(this, new DiscreteCoordinates(1+i, 14)));
        }


    }
}
