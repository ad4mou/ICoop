package ch.epfl.cs107.icoop.icoop.area;

import ch.epfl.cs107.icoop.DialogHandler;
import ch.epfl.cs107.icoop.ICoop;
import ch.epfl.cs107.icoop.actor.*;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.signal.logic.And;
import ch.epfl.cs107.play.signal.logic.Logic;
import ch.epfl.cs107.play.signal.logic.Or;

/*
 *	Author:      Adam
 */
public class SanctumEntrance extends ICoopArea implements Logic {
    private Chest[] chests = new Chest[2];
    private static boolean chestDialog = false;
    private static DialogHandler ICoop;

    /**
     * Creates all the objects and actors in the SanctumEntrance area, including doors, chests, hearts, and more.
     */
    @Override
    protected void createArea() {
        createObjects();
        super.createArea();

    }


    /**
     * Constructor to initialize the SanctumEntrance area with a given DialogHandler.
     *
     * @param ICoop The dialog handler responsible for managing dialogues in this area.
     */
    public SanctumEntrance(DialogHandler ICoop) {
        super();
        this.ICoop = ICoop;
    }


    /**
     * Returns the title of the area.
     *
     * @return the string "SanctumEntrance" representing the title of the area.
     */
    public String getTitle() {
        return "SanctumEntrance";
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
        if (element) return new DiscreteCoordinates(9, 10);
        else return new DiscreteCoordinates(10, 10);
    }

    /**
     * Trigger the chest dialog if it hasn't been triggered yet.
     * This method ensures the chest dialog is only published once.
     */
    public static void chestDialog() {
        if (!chestDialog) {
            ICoop.publish("chest");
            chestDialog = true;
        }
    }


    /**
     * Returns whether the area condition is active, which occurs when both chests are activated.
     *
     * @return true if both chests are activated, false otherwise.
     */
    public boolean isOn(){
        if (!isCreated()) return false;
        return (new And(chests[0], chests[1])).isOn();
    }
    /**
     * Returns whether the area condition is inactive, which occurs when at least one chest is not activated.
     *
     * @return true if at least one chest is not activated, false if both are activated.
     */
    public boolean isOff(){
        if (!isCreated()) return true;
        return (new And(chests[0], chests[1])).isOff();
    }


    /**
     * Creates all the Actors for this Area
     */
    private void createObjects() {

        DiscreteCoordinates[] arrivalCoordinates = {new DiscreteCoordinates(7,1),new DiscreteCoordinates(8,1)};
        addActor(new Door("Sanctum", Logic.TRUE, arrivalCoordinates, this, new DiscreteCoordinates(9,15),
                new DiscreteCoordinates(10,15),new DiscreteCoordinates(11,15), new DiscreteCoordinates(8,15)));

        //contains 5 Bombs, 1 staff, 3 orbs
        chests[0] = new Chest(this, new DiscreteCoordinates(5, 15),
                new Bomb(this), new Bomb(this), new Bomb(this), new Bomb(this), new Bomb(this),
                new Staff(this, true), new Staff(this, false),
                new Orb(this,false), new Orb(this,true), new Orb(this, false),
                new Orb(this,true), new Orb(this,false), new Orb(this,true));
        chests[1] = chests[0].clone();
        chests[1].setPosition(new DiscreteCoordinates(14,15));

        addActor(chests[0]);
        addActor(chests[1]);
        for(int i = 0; i < 5; i++){
            addActor(new Heart(this, new DiscreteCoordinates(3, 7+i)));
        }
        for(int i = 0; i < 5; i++){
            addActor(new Heart(this, new DiscreteCoordinates(16, 7+i)));
        }
    }


}
