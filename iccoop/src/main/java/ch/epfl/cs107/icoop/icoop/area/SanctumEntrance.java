package ch.epfl.cs107.icoop.icoop.area;

import ch.epfl.cs107.icoop.actor.*;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.signal.logic.And;
import ch.epfl.cs107.play.signal.logic.Logic;

/*
 *	Author:      Adam
 */
public class SanctumEntrance extends ICoopArea {

    @Override
    protected void createArea() {
        createObjects();
        super.createArea();

    }

    public String getTitle() {
        return "SanctumEntrance";
    }


    @Override
    public DiscreteCoordinates getPlayerSpawnPosition(boolean element) {
        if (element) return new DiscreteCoordinates(9, 12);
        else return new DiscreteCoordinates(10, 12);
    }



    /**
     * Creates all the Actors for this Area
     */
    private void createObjects() {

        DiscreteCoordinates[] arrivalCoordinates = {new DiscreteCoordinates(7,1),new DiscreteCoordinates(8,1)};
        addActor(new Door("Sanctum", Logic.TRUE, arrivalCoordinates, this, new DiscreteCoordinates(9,14), new DiscreteCoordinates(10,14)));

        Bomb bomb1 = new Bomb(this, new DiscreteCoordinates(1, 2));
        Bomb bomb2 = new Bomb(this, new DiscreteCoordinates(2, 3));
        Bomb bomb3 = new Bomb(this, new DiscreteCoordinates(3, 4));
        Bomb bomb4 = new Bomb(this, new DiscreteCoordinates(4, 5));
        Bomb bomb5 = new Bomb(this, new DiscreteCoordinates(5, 6));
        addActor(new Chest(this, new DiscreteCoordinates(13, 10),bomb1,bomb2,bomb3,bomb4,bomb5));
        addActor(new Chest(this, new DiscreteCoordinates(7, 10),bomb1,bomb2,bomb3,bomb4,bomb5));
    }


}
