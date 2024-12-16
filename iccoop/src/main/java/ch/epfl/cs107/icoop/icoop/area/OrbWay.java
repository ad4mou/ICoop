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
import ch.epfl.cs107.play.signal.logic.And;
import ch.epfl.cs107.play.signal.logic.Logic;
import ch.epfl.cs107.play.signal.logic.Not;
import ch.epfl.cs107.play.window.Window;

import java.util.ArrayList;

/*
 *	Author:      Adam
 */
public class OrbWay extends ICoopArea implements Logic {
    private DialogHandler ICoop;
    private Orb[] orbs = new Orb[2];

    public OrbWay(DialogHandler ICoop) {
        super();
        this.ICoop = ICoop;
    }

    @Override
    protected void createArea() {
        createObjects();
        super.createArea();
    }

    /**
     * @return the name of the Area
     */
    public String getTitle() {
        return "OrbWay";
    }

    @Override
    public boolean isOn(){
        if (!isCreated()) return false;
        return new And(orbs[0], orbs[1]).isOn();
    }
    @Override
    public boolean isOff(){
        if (!isCreated()) return true;
        return new And(orbs[0], orbs[1]).isOff();
    }

    @Override
    public DiscreteCoordinates getPlayerSpawnPosition(boolean element) {
        if (element) return new DiscreteCoordinates(1, 5);
        else return new DiscreteCoordinates(1, 12);
    }

    /**
     * Creates all the Objects for this Area
     */
    private void createObjects() {
        DiscreteCoordinates[] arrivalCoordinates = new DiscreteCoordinates[2];
        arrivalCoordinates[0] = new DiscreteCoordinates(18, 16);
        arrivalCoordinates[1] = new DiscreteCoordinates(18, 15);

        addActor(new Door("Spawn", Logic.TRUE, arrivalCoordinates, this,
                new DiscreteCoordinates(0, 14), new DiscreteCoordinates(0, 13), new DiscreteCoordinates(0, 12),
                new DiscreteCoordinates(0, 11), new DiscreteCoordinates(0, 10)));

        addActor(new Door("Spawn", Logic.TRUE, arrivalCoordinates, this,
                new DiscreteCoordinates(0, 8), new DiscreteCoordinates(0, 7), new DiscreteCoordinates(0, 6),
                new DiscreteCoordinates(0, 5), new DiscreteCoordinates(0, 4)));

        orbs[0] =new Orb(this, new DiscreteCoordinates(17, 12), Orb.OrbType.FIRE, ICoop);
        orbs[1] = new Orb(this, new DiscreteCoordinates(17, 6), Orb.OrbType.WATER, ICoop);
        addActor(orbs[0]);
        addActor( orbs[1]);

        addActor(new Heart(this, new DiscreteCoordinates(8, 4)));
        addActor(new Heart(this, new DiscreteCoordinates(10, 6)));
        addActor(new Heart(this, new DiscreteCoordinates(5, 13)));
        addActor(new Heart(this, new DiscreteCoordinates(10, 11)));

        PressurePlate plate1 = new PressurePlate(this, new DiscreteCoordinates(5, 7));
        PressurePlate plate2 = new PressurePlate(this, new DiscreteCoordinates(5, 10));
        addActor(plate1);
        addActor(plate2);

        for (int i = 0; i < 5; i++) {
            addActor(new FireWall(this, Orientation.LEFT, new DiscreteCoordinates(12, 10 + i), new Not(plate1)));
            addActor(new WaterWall(this, Orientation.LEFT, new DiscreteCoordinates(12, 4 + i), new Not(plate2)));
        }
    }
}

