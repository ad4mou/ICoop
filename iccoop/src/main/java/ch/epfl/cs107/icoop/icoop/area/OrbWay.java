package ch.epfl.cs107.icoop.icoop.area;

import ch.epfl.cs107.icoop.DialogHandler;
import ch.epfl.cs107.icoop.ICoop;
import ch.epfl.cs107.icoop.actor.*;
import ch.epfl.cs107.play.engine.actor.Background;
import ch.epfl.cs107.play.engine.actor.Foreground;
import ch.epfl.cs107.play.io.FileSystem;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.signal.logic.Logic;
import ch.epfl.cs107.play.signal.logic.Not;
import ch.epfl.cs107.play.window.Window;

import java.util.ArrayList;

/*
 *	Author:      Adam
 */
public class OrbWay extends ICoopArea{
    private final Door[] doors = new Door[2];
    private Orb[] orbs = new Orb[2];
    private DialogHandler ICoop;
    private final FireWall[] fireWalls = new FireWall[5];
    private final WaterWall[] waterWalls = new WaterWall[5];
    private FireWall testwall;
    private WaterWall testwall2;
    private final Heart[] hearts = new Heart[4];
    private PressurePlate[] pressurePlates = new PressurePlate[2];
    private ArrayList <ICoopCollectable> collectables= new ArrayList<ICoopCollectable>();
    private ArrayList <ElementalWall> walls = new ArrayList <ElementalWall>();


    public OrbWay(DialogHandler ICoop) {
        super();
        this.ICoop = ICoop;
    }
    @Override
    protected void createArea() {
        registerActor(new Background(this));
        registerActor(new Foreground(this));
        createObjects();
    }

    /**
     * @return the name of the Area
     */
    public String getTitle() {
        return "OrbWay";
    }


    @Override
    public DiscreteCoordinates getPlayerSpawnPosition(boolean element) {
        if (element) return new DiscreteCoordinates(1, 5);
        else return new DiscreteCoordinates(1, 12);
    }
    /**
     * Creates all the Doors for this Area
     */
    private void createObjects() {
        DiscreteCoordinates[] arrivalCoordinates = new DiscreteCoordinates[2];
        arrivalCoordinates[0] = new DiscreteCoordinates(18, 16);
        arrivalCoordinates[1] = new DiscreteCoordinates(18, 15);

        doors[0] = new Door("Spawn", Logic.TRUE, arrivalCoordinates, this,
                new DiscreteCoordinates(0, 14),new DiscreteCoordinates(0, 13), new DiscreteCoordinates(0,12),
                new DiscreteCoordinates(0,11), new DiscreteCoordinates(0,10));

        doors[1] = new Door("Spawn", Logic.TRUE, arrivalCoordinates, this,
                new DiscreteCoordinates(0, 8),  new DiscreteCoordinates(0,7), new DiscreteCoordinates(0,6),
                new DiscreteCoordinates(0,5), new DiscreteCoordinates(0,4));
        for (Door door : doors) {
            door.enterArea(this, door.getCurrentMainCellCoordinates());
        }

        orbs[0] = new Orb(this, new DiscreteCoordinates(17,12), Orb.OrbType.FIRE, ICoop );
        orbs[1] = new Orb(this, new DiscreteCoordinates(17,6), Orb.OrbType.WATER, ICoop);
        for (Orb orb : orbs ) {
            orb.enterArea(this, orb.getCurrentMainCellCoordinates());
            collectables.add(orb);
        }

        hearts[0] = new Heart(this, new DiscreteCoordinates(8,4));
        hearts[1] = new Heart(this, new DiscreteCoordinates(10,6));
        hearts[2] = new Heart(this, new DiscreteCoordinates(5, 13));
        hearts[3] = new Heart(this, new DiscreteCoordinates(10, 11));

        for (Heart heart : hearts){
            heart.enterArea(this, heart.getCurrentMainCellCoordinates());
            collectables.add(heart);
        }

        pressurePlates[0] = new PressurePlate(this, new DiscreteCoordinates(5,7));
        pressurePlates[1] = new PressurePlate(this, new DiscreteCoordinates(5,10));
        for (PressurePlate pressurePlate : pressurePlates){
            pressurePlate.enterArea(this, pressurePlate.getCurrentMainCellCoordinates());
        }
        for (int i=0; i<fireWalls.length; i++){
            fireWalls[i] = new FireWall(this, Orientation.LEFT, new DiscreteCoordinates(12, 10+i), new Not(pressurePlates[0]) );
            fireWalls[i].enterArea(this, fireWalls[i].getCurrentMainCellCoordinates());
            walls.add(fireWalls[i]);
            waterWalls[i] = new WaterWall(this, Orientation.LEFT, new DiscreteCoordinates(12, 4+i), new Not(pressurePlates[1]));
            waterWalls[i].enterArea(this, waterWalls[i].getCurrentMainCellCoordinates());
            walls.add(waterWalls[i]);
        }

        testwall =  new FireWall(this, Orientation.LEFT, new DiscreteCoordinates(7,6), Logic.TRUE);
        testwall.enterArea(this, testwall.getCurrentMainCellCoordinates());
        testwall2 = new WaterWall(this, Orientation.LEFT, new DiscreteCoordinates(7,12), Logic.TRUE);
        testwall2.enterArea(this, testwall2.getCurrentMainCellCoordinates());




    }

    public ArrayList<ICoopCollectable> getCollectables() {
        return collectables;
    }

    @Override
    public ArrayList<ElementalWall> getWalls() { return walls;}

    @Override
    public Explosif getBombs() {return null;}

    @Override
    public Rocher getRocks(){ return null;}
}
