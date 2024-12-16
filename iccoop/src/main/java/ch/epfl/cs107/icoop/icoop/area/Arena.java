package ch.epfl.cs107.icoop.icoop.area;

import ch.epfl.cs107.icoop.ICoopBehavior;
import ch.epfl.cs107.icoop.actor.*;
import ch.epfl.cs107.play.engine.actor.Background;
import ch.epfl.cs107.play.engine.actor.Foreground;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.signal.logic.And;
import ch.epfl.cs107.play.signal.logic.Logic;

import java.util.ArrayList;
import java.util.List;

/*
 *	Author:      Adam
 */
public class Arena extends ICoopArea implements Logic {
    private Key[] keys= new Key[2];
    private boolean isCreated = false;


    @Override
    protected void createArea() {
        createObjects();
        isCreated = true;
        super.createArea();

    }

    public String getTitle() {
        return "Arena";
    }


    @Override
    public DiscreteCoordinates getPlayerSpawnPosition(boolean element) {
        if (element) return new DiscreteCoordinates(14, 6);
        else return new DiscreteCoordinates(13, 6);
    }
    @Override
    public boolean isOn(){
        if (!isCreated) return false;
        return new And(keys[0], keys[1]).isOn();
    }

    @Override
    public boolean isOff(){
        if (!isCreated) return true;
        return new And(keys[0], keys[1]).isOff();
    }


    /**
     * Creates all the Doors for this Area
     */
    private void createObjects() {

        keys[0] = new Key(this, new DiscreteCoordinates(9,4), true);
        keys[1] = new Key(this, new DiscreteCoordinates(9,16), false);
        addActor(keys[0]); addActor(keys[1]);

        DiscreteCoordinates[] arrivalCoordinates = new DiscreteCoordinates[2];
        arrivalCoordinates[0] = new DiscreteCoordinates(7,7 );
        arrivalCoordinates[1] = new DiscreteCoordinates(8, 7);
        addActor(new Teleporter("Spawn", new And(keys[0], keys[1]), arrivalCoordinates, this, new DiscreteCoordinates(10,11)));


    }



}
