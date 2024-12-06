package ch.epfl.cs107.icoop.icoop.area;

import ch.epfl.cs107.icoop.DialogHandler;
import ch.epfl.cs107.icoop.ICoop;
import ch.epfl.cs107.icoop.actor.Door;
import ch.epfl.cs107.icoop.actor.Explosif;
import ch.epfl.cs107.icoop.actor.Orb;
import ch.epfl.cs107.icoop.actor.Rocher;
import ch.epfl.cs107.play.engine.actor.Background;
import ch.epfl.cs107.play.engine.actor.Dialog;
import ch.epfl.cs107.play.engine.actor.Foreground;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.signal.logic.Logic;

/*
 *	Author:      Adam
 */
public class Spawn extends ICoopArea {
    private Door[] doors = new Door[1];
    private Rocher rock;
    private Explosif bomb;
    private static DialogHandler ICoop;
    public static boolean welcome = false;

    public Spawn(DialogHandler ICoop) {
        super();
        this.ICoop = ICoop;
    }
    @Override
    protected void createArea() {

        registerActor(new Background(this));
        registerActor(new Foreground(this));
        createDoors();
        for (Door door : doors) {
            door.enterArea(this,door.getCurrentMainCellCoordinates());
        }
        bomb = new Explosif(this, Orientation.DOWN,new DiscreteCoordinates(11,10), 50);
        rock = new Rocher(this, Orientation.DOWN, new DiscreteCoordinates(10,10));
        bomb.enterArea(this,bomb.getCurrentMainCellCoordinates());
        rock.enterArea(this,rock.getCurrentMainCellCoordinates());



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
    public DiscreteCoordinates getPlayerSpawnPosition(boolean element) {
            if (element) return new DiscreteCoordinates(14, 6);
            else return new DiscreteCoordinates(13, 6);
        }




    /**
     * Creates all the Doors for this Area
     */
    private void createDoors() {
        DiscreteCoordinates[] arrivalCoordinates = new DiscreteCoordinates[2];
        arrivalCoordinates[0] = new DiscreteCoordinates(1, 12);
        arrivalCoordinates[1] = new DiscreteCoordinates(1, 5);
        doors[0] = new Door("OrbWay", Logic.TRUE, arrivalCoordinates, this,
                new DiscreteCoordinates(19, 15),new DiscreteCoordinates(19,16) );

    }

    @Override
    public Orb[] getOrbs(){return null;}

   @Override
    public Explosif getBombs(){ return bomb;}

    @Override
    public Rocher getRocks(){ return rock;
    }
}
