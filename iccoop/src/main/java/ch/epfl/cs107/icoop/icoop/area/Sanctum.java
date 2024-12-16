package ch.epfl.cs107.icoop.icoop.area;

import ch.epfl.cs107.play.math.DiscreteCoordinates;

/*
 *	Author:      Adam
 */
public class Sanctum extends ICoopArea {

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

    /**
     * Creates all the Actors for this Area
     */
    private void createObjects() {


    }
}
