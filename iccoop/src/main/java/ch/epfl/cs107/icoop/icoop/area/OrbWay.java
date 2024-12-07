package ch.epfl.cs107.icoop.icoop.area;

import ch.epfl.cs107.icoop.DialogHandler;
import ch.epfl.cs107.icoop.actor.*;
import ch.epfl.cs107.play.engine.actor.Background;
import ch.epfl.cs107.play.engine.actor.Foreground;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.signal.logic.Logic;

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

    public OrbWay(DialogHandler ICoop) {
        super();
        this.ICoop = ICoop;
    }
    @Override
    protected void createArea() {
        registerActor(new Background(this));
        registerActor(new Foreground(this));
        createObjects();
        for (Door door : doors) {
            door.enterArea(this, door.getCurrentMainCellCoordinates());
        }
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
    public Orb[] getOrbs(){
        return orbs;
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

        orbs[0] = new Orb(this, new DiscreteCoordinates(17,12), Orb.OrbType.FIRE, ICoop );
        orbs[0].enterArea(this, orbs[0].getCurrentMainCellCoordinates());

        orbs[1] = new Orb(this, new DiscreteCoordinates(17,6), Orb.OrbType.WATER, ICoop);
        orbs[1].enterArea(this, orbs[1].getCurrentMainCellCoordinates());

        for (int i=0; i<fireWalls.length; i++){
            fireWalls[i] = new FireWall(this, Orientation.LEFT, new DiscreteCoordinates(12, 10+i), Logic.TRUE);
            fireWalls[i].enterArea(this, fireWalls[i].getCurrentMainCellCoordinates());
            waterWalls[i] = new WaterWall(this, Orientation.LEFT, new DiscreteCoordinates(12, 4+i), Logic.TRUE);
            waterWalls[i].enterArea(this, waterWalls[i].getCurrentMainCellCoordinates());
        }

        testwall =  new FireWall(this, Orientation.LEFT, new DiscreteCoordinates(7,6), Logic.TRUE);
        testwall.enterArea(this, testwall.getCurrentMainCellCoordinates());
        testwall2 = new WaterWall(this, Orientation.LEFT, new DiscreteCoordinates(7,12), Logic.TRUE);
        testwall2.enterArea(this, testwall2.getCurrentMainCellCoordinates());



    }


    @Override
    public Explosif getBombs() {return null;}

    @Override
    public Rocher getRocks(){ return null;}
}
