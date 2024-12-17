package ch.epfl.cs107.icoop.icoop.area;

import ch.epfl.cs107.icoop.DialogHandler;
import ch.epfl.cs107.icoop.actor.Boss;
import ch.epfl.cs107.icoop.actor.Diamond;
import ch.epfl.cs107.icoop.actor.Obstacle;
import ch.epfl.cs107.play.math.DiscreteCoordinates;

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


    }
}
