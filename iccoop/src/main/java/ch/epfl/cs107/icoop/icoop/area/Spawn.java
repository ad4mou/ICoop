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
import java.util.List;

/*
 *	Author:      Adam
 */
public class Spawn extends ICoopArea {
    private Door[] doors = new Door[2];
    private Rocher rock;
    private Explosif bomb;
    private static DialogHandler ICoop;
    public static boolean welcome = false;
    private ArrayList <ICoopCollectable> collectables= new ArrayList<ICoopCollectable>();
    private List<Staff> staffs = new ArrayList<>();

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
        DiscreteCoordinates[] arrivalCoordinates2 = new DiscreteCoordinates[2];
        arrivalCoordinates2[0] = new DiscreteCoordinates(2, 39);
        arrivalCoordinates2[1] = new DiscreteCoordinates(3, 39);
        doors[1] = new Door("Maze", Logic.TRUE, arrivalCoordinates2, this, new DiscreteCoordinates(4,0), new DiscreteCoordinates(5,0));

        for (Door door : doors) {
            door.enterArea(this,door.getCurrentMainCellCoordinates());
        }
        bomb = new Explosif(this, new DiscreteCoordinates(11,10));
        rock = new Rocher(this, new DiscreteCoordinates(10,10));
        bomb.enterArea(this,bomb.getCurrentMainCellCoordinates());
        rock.enterArea(this,rock.getCurrentMainCellCoordinates());

        Staff staff = new Staff(this, new DiscreteCoordinates(12,5), true);
        staff.enterArea(this,staff.getCurrentMainCellCoordinates());
        staffs.add(staff);
    }



    @Override
    public ArrayList<ICoopCollectable> getCollectables() {
        return collectables;
    }

    @Override
    public ArrayList<ElementalWall> getWalls() { return null; }

   @Override
    public Explosif getBombs(){ return bomb;}

    @Override
    public Rocher getRocks(){ return rock;
    }


}
