package ch.epfl.cs107.icoop.icoop.area;

import ch.epfl.cs107.icoop.actor.Door;
import ch.epfl.cs107.icoop.actor.Key;
import ch.epfl.cs107.icoop.actor.Teleporter;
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

        //2 chests to create
    }


}
