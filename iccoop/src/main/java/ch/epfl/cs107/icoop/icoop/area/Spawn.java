package ch.epfl.cs107.icoop.icoop.area;

import ch.epfl.cs107.icoop.DialogHandler;
import ch.epfl.cs107.icoop.actor.*;
import ch.epfl.cs107.icoop.handler.ICoopItem;
import ch.epfl.cs107.play.engine.actor.Background;
import ch.epfl.cs107.play.engine.actor.Foreground;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.signal.logic.Logic;
import ch.epfl.cs107.play.signal.logic.MultipleAnd;
import ch.epfl.cs107.play.window.Canvas;

import java.util.ArrayList;
import java.util.List;

/*
 *	Author:      Adam
 */
public class Spawn extends ICoopArea implements Logic {
    private static DialogHandler ICoop;
    public static boolean welcome = false;
    private MainDoor mainDoor;
    private Logic challenge;
    public static boolean won = false;

    /**
     * Constructor to initialize the Spawn area with a given DialogHandler and challenge conditions.
     *
     * @param ICoop The dialog handler responsible for managing dialogues in this area.
     * @param challenge Logic conditions that determine when the main door can be accessed.
     */
    public Spawn(DialogHandler ICoop, Logic ... challenge) {
        super();
        this.challenge = new MultipleAnd(challenge);
        this.ICoop = ICoop;
    }
    /**
     * Creates all the objects and actors in the Spawn area, including doors, main door, and other interactive elements.
     */
    @Override
    protected void createArea() {
        createObjects();
        super.createArea();

    }

    /**
     * Triggers the welcome dialog if it hasn't been triggered yet.
     * This method ensures the welcome dialog is only published once.
     */
    public static void beginningDialog(){
        if (!welcome) {
            welcome = true;
            ICoop.publish("welcome");

        }
    }

    /**
     * Returns the title of the area.
     *
     * @return the string "Spawn" representing the title of the area.
     */
    public String getTitle() {
        return "Spawn";
    }


    /**
     * Returns whether the area condition is active, which is based on the state of the main door.
     *
     * @return true if the main door is on and not launching a dialog, false otherwise.
     */
    @Override
    public boolean isOn(){
        if (mainDoor.isOn()) return mainDoor.isDialogFinished();
        else return false;
    }
    /**
     * Returns whether the area condition is inactive, based on the state of the main door.
     *
     * @return true if the main door is off, false otherwise.
     */
    @Override
    public boolean isOff(){
        if (mainDoor.isOn()) return !mainDoor.isDialogFinished();
        else return true;
    }



    /**
     * Returns the spawn position for the player based on the element flag.
     * If the element is true, it returns one spawn position; otherwise, it returns another.
     *
     * @param element A boolean flag to differentiate between two players (true for one, false for the other).
     * @return the spawn coordinates for the player.
     */
    @Override
    public DiscreteCoordinates getPlayerSpawnPosition(boolean element) {
            if (element) return new DiscreteCoordinates(14, 6);
            else return new DiscreteCoordinates(13, 6);
    }

    /**
     * Updates the state of the area, triggering victory or dialog events based on the main door's state.
     *
     * @param deltaTime The time elapsed since the last update.
     */
    @Override
    public void update(float deltaTime){
        if (mainDoor.isLaunchDialog()){
            if (mainDoor.isOn()){
                ICoop.publish("victory");
                won = true;
            }
            else {
                ICoop.publish("key_required");
            }
            mainDoor.dialogDone();

        }
        super.update(deltaTime);

    }



    /**
     * Creates all the objects for this Area
     */
    private void createObjects() {
        DiscreteCoordinates[] arrivalCoordinates = new DiscreteCoordinates[2];
        arrivalCoordinates[0] = new DiscreteCoordinates(1, 12);
        arrivalCoordinates[1] = new DiscreteCoordinates(1, 5);
        addActor(new Door("OrbWay", Logic.TRUE, arrivalCoordinates, this,
                new DiscreteCoordinates(19, 15),new DiscreteCoordinates(19,16) ));

        DiscreteCoordinates[] arrivalCoordinates2 = new DiscreteCoordinates[2];
        arrivalCoordinates2[0] = new DiscreteCoordinates(2, 39);
        arrivalCoordinates2[1] = new DiscreteCoordinates(3, 39);
        addActor(new Door("Maze", Logic.TRUE, arrivalCoordinates2, this, new DiscreteCoordinates(4,0), new DiscreteCoordinates(5,0)));

        mainDoor = new MainDoor(challenge,this, new DiscreteCoordinates(6,11) );
        addActor(mainDoor);

        DiscreteCoordinates[] arrivalCoordinates3 = {new DiscreteCoordinates(10,1),new DiscreteCoordinates(9,1)};
        addActor(new Door("SanctumEntrance", this, arrivalCoordinates3,this, new DiscreteCoordinates(6,11) ));


        addActor(new Bomb(this, new DiscreteCoordinates(11,10)));
        addActor(new Rock(this, new DiscreteCoordinates(10,10)));


    }


}
