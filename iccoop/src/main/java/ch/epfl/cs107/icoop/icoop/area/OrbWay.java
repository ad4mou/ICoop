package ch.epfl.cs107.icoop.icoop.area;

import ch.epfl.cs107.icoop.DialogHandler;
import ch.epfl.cs107.icoop.actor.Door;
import ch.epfl.cs107.icoop.actor.Explosif;
import ch.epfl.cs107.icoop.actor.Rocher;
import ch.epfl.cs107.play.engine.actor.Background;
import ch.epfl.cs107.play.engine.actor.Foreground;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.signal.logic.Logic;

/*
 *	Author:      Adam
 */
public class OrbWay extends ICoopArea{
    private final Door[] doors = new Door[2];
    private DialogHandler ICoop;

    public OrbWay(DialogHandler ICoop) {
        super();
        this.ICoop = ICoop;
    }
    @Override
    protected void createArea() {
        registerActor(new Background(this));
        registerActor(new Foreground(this));
        createDoors();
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

    /**
     * Creates all the Doors for this Area
     */
    private void createDoors() {
        DiscreteCoordinates[] arrivalCoordinates = new DiscreteCoordinates[2];
        arrivalCoordinates[0] = new DiscreteCoordinates(18, 16);
        arrivalCoordinates[1] = new DiscreteCoordinates(18, 15);

        doors[0] = new Door("Spawn", Logic.TRUE, arrivalCoordinates, this,
                new DiscreteCoordinates(0, 14),new DiscreteCoordinates(0, 13), new DiscreteCoordinates(0,12),
                new DiscreteCoordinates(0,11), new DiscreteCoordinates(0,10));

        doors[1] = new Door("Spawn", Logic.TRUE, arrivalCoordinates, this,
                new DiscreteCoordinates(0, 8),  new DiscreteCoordinates(0,7), new DiscreteCoordinates(0,6),
                new DiscreteCoordinates(0,5), new DiscreteCoordinates(0,4));
    }

    @Override
    public Explosif getBombs() {return null;}

    @Override
    public Rocher getRocks(){ return null;}
}
