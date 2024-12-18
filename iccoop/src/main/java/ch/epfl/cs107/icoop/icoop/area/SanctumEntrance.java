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

    @Override
    protected void createArea() {
        createObjects();
        super.createArea();

    }

    public SanctumEntrance(DialogHandler ICoop) {
        super();
        this.ICoop = ICoop;
    }


    public String getTitle() {
        return "SanctumEntrance";
    }


    @Override
    public DiscreteCoordinates getPlayerSpawnPosition(boolean element) {
        if (element) return new DiscreteCoordinates(9, 10);
        else return new DiscreteCoordinates(10, 10);
    }

    public static void chestDialog() {
        if (!chestDialog) {
            ICoop.publish("chest");
            chestDialog = true;
        }
    }


    public boolean isOn(){
        if (!isCreated()) return false;
        return (new And(chests[0], chests[1])).isOn();
    }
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
        DiscreteCoordinates[] arrivalCoordinates2 = {new DiscreteCoordinates(6,9),new DiscreteCoordinates(7,9)};
        addActor(new Door("Spawn", Logic.TRUE, arrivalCoordinates2, this, new DiscreteCoordinates(9,0),
                new DiscreteCoordinates(10,0),new DiscreteCoordinates(11,0), new DiscreteCoordinates(8,0)));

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
