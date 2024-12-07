package ch.epfl.cs107.icoop.icoop.area;

import ch.epfl.cs107.icoop.DialogHandler;
import ch.epfl.cs107.icoop.ICoop;
import ch.epfl.cs107.icoop.actor.*;
import ch.epfl.cs107.play.engine.actor.Background;
import ch.epfl.cs107.play.engine.actor.Dialog;
import ch.epfl.cs107.play.engine.actor.Foreground;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.signal.logic.Logic;

import java.util.ArrayList;

/*
 *	Author:      Adam
 */
public class Spawn extends ICoopArea {
    private Door[] doors = new Door[1];
    private Rocher rock;
    private Explosif bomb;
    private static DialogHandler ICoop;
    public static boolean welcome = false;
    private ArrayList <ICoopCollectable> collectables= new ArrayList<ICoopCollectable>();
    private FireWall testwall;
    private ArrayList <ElementalWall> walls = new ArrayList <ElementalWall>();

    public Spawn(DialogHandler ICoop) {
        super();
        this.ICoop = ICoop;
    }
    @Override
    protected void createArea() {

        registerActor(new Background(this));
        registerActor(new Foreground(this));
        createObjects();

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
    private void createObjects() {
        DiscreteCoordinates[] arrivalCoordinates = new DiscreteCoordinates[2];
        arrivalCoordinates[0] = new DiscreteCoordinates(1, 12);
        arrivalCoordinates[1] = new DiscreteCoordinates(1, 5);
        doors[0] = new Door("OrbWay", Logic.TRUE, arrivalCoordinates, this,
                new DiscreteCoordinates(19, 15),new DiscreteCoordinates(19,16) );
        for (Door door : doors) {
            door.enterArea(this,door.getCurrentMainCellCoordinates());
        }
        bomb = new Explosif(this, Orientation.DOWN,new DiscreteCoordinates(11,10), 50);
        rock = new Rocher(this, Orientation.DOWN, new DiscreteCoordinates(10,10));
        bomb.enterArea(this,bomb.getCurrentMainCellCoordinates());
        collectables.add(bomb);
        rock.enterArea(this,rock.getCurrentMainCellCoordinates());
        testwall =  new FireWall(this, Orientation.LEFT, new DiscreteCoordinates(7,7), Logic.FALSE);
        testwall.enterArea(this, testwall.getCurrentMainCellCoordinates());
        walls.add(testwall);

    }



    @Override
    public ArrayList<ICoopCollectable> getCollectables() {
        return collectables;
    }

    @Override
    public ArrayList<ElementalWall> getWalls() { return walls; }

   @Override
    public Explosif getBombs(){ return bomb;}

    @Override
    public Rocher getRocks(){ return rock;
    }
}
