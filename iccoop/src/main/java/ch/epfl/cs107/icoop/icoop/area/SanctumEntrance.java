package ch.epfl.cs107.icoop.icoop.area;

import ch.epfl.cs107.icoop.actor.*;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.signal.logic.And;
import ch.epfl.cs107.play.signal.logic.Logic;
import ch.epfl.cs107.play.signal.logic.Or;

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
        if (element) return new DiscreteCoordinates(9, 1);
        else return new DiscreteCoordinates(10, 1);
    }



    /**
     * Creates all the Actors for this Area
     */
    private void createObjects() {

        DiscreteCoordinates[] arrivalCoordinates = {new DiscreteCoordinates(7,1),new DiscreteCoordinates(8,1)};
        addActor(new Door("Sanctum", Logic.TRUE, arrivalCoordinates, this, new DiscreteCoordinates(9,15),
                new DiscreteCoordinates(10,15),new DiscreteCoordinates(11,15), new DiscreteCoordinates(8,15)));
        DiscreteCoordinates[] arrivalCoordinates2 = {new DiscreteCoordinates(6,9),new DiscreteCoordinates(7,9)};
        addActor(new Door("Spawn", Logic.TRUE, arrivalCoordinates2, this, new DiscreteCoordinates(9,0),
                new DiscreteCoordinates(10,0),new DiscreteCoordinates(11,0), new DiscreteCoordinates(8,0)));

        //contains 5 Bombs, 1 staff, 3 orbs
        Chest chest = new Chest(this, new DiscreteCoordinates(5, 15),
                new Bomb(this), new Bomb(this), new Bomb(this), new Bomb(this), new Bomb(this),
                new Staff(this, true), new Staff(this, false),
                new Orb(this,false), new Orb(this,true), new Orb(this, false),
                new Orb(this,true), new Orb(this,false), new Orb(this,true));
        Chest chest2 = chest.clone();
        chest2.setPosition(new DiscreteCoordinates(14,15));

        addActor(chest);
        addActor(chest2);
    }


}
