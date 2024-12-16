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
    private Door secretDoor;


    public Spawn(DialogHandler ICoop, Logic ... challenge) {
        super();
        this.challenge = new MultipleAnd(challenge);
        this.ICoop = ICoop;
    }
    @Override
    protected void createArea() {
        createObjects();
        super.createArea();

    }

    public static void beginningDialog(){
        if (!welcome) {
            ICoop.publish("welcome");
            welcome = true;
        }
    }

    public String getTitle() {
        return "Spawn";
    }

    @Override
    public boolean isOn(){
        if (mainDoor.isOn()) return !mainDoor.isLaunchDialog();
        else return false;
    }
    @Override
    public boolean isOff(){
        return mainDoor.isOff();
    }

    @Override
    public DiscreteCoordinates getPlayerSpawnPosition(boolean element) {
            if (element) return new DiscreteCoordinates(14, 6);
            else return new DiscreteCoordinates(13, 6);
    }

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
     * Creates all the Doors for this Area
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

        DiscreteCoordinates[] arrivalCoordinates3 = {new DiscreteCoordinates(9,12),new DiscreteCoordinates(10,12)};
        addActor(new Door("SanctumEntrance",this, arrivalCoordinates3,this, new DiscreteCoordinates(6,11) ));


        addActor(new Bomb(this, new DiscreteCoordinates(11,10)));
        addActor(new Rock(this, new DiscreteCoordinates(10,10)));

        List<ICoopCollectable> chestItems = new ArrayList<>();
        chestItems.add(new Bomb(this, new DiscreteCoordinates(5, 5)));
        Chest chest = new Chest(this, new DiscreteCoordinates(5, 5), chestItems);
        addActor(chest);
    }


}
