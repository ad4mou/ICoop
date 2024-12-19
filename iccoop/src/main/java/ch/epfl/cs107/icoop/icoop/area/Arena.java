package ch.epfl.cs107.icoop.icoop.area;

import ch.epfl.cs107.icoop.DialogHandler;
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
    private static DialogHandler ICoop;
    private static boolean dialogDone = false;


    public Arena(DialogHandler ICoop) {
        super();
        this.ICoop = ICoop;

    }


    /**
     * Method called to create the specific elements of the arena.
     * It adds objects and initializes the keys and teleporters.
     */
    @Override
    protected void createArea() {
        createObjects();
        super.createArea();

    }

    /**
     * Returns the title of the arena.
     *
     * @return the title "Arena".
     */
    public String getTitle() {
        return "Arena";
    }



    /**
     * Returns the spawn position for a player based on the element.
     *
     * @param element an indicator to differentiate players (true for one player, false for the other).
     * @return the associated spawn coordinates.
     */
    @Override
    public DiscreteCoordinates getPlayerSpawnPosition(boolean element) {
        if (element) return new DiscreteCoordinates(14, 6);
        else return new DiscreteCoordinates(13, 6);
    }
    /**
     * Checks if the logical condition of the arena is activated.
     * The state is activated only if all keys are activated.
     *
     * @return true if the logical conditions are activated, false otherwise.
     */
    @Override
    public boolean isOn(){
        if (!isCreated()) return false;
        return new And(keys[0], keys[1]).isOn();
    }

    /**
     * Checks if the logical condition of the arena is deactivated.
     * The state is deactivated if the keys are not all activated.
     *
     * @return true if the logical conditions are deactivated, false otherwise.
     */
    @Override
    public boolean isOff(){
        if (!isCreated()) return true;
        return new And(keys[0], keys[1]).isOff();
    }

    public static void startDialog(){
        if (!dialogDone) {
            ICoop.publish("life_for_life");
            dialogDone = true;
        }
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
