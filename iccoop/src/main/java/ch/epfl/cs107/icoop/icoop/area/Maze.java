package ch.epfl.cs107.icoop.icoop.area;

import ch.epfl.cs107.icoop.DialogHandler;
import ch.epfl.cs107.icoop.actor.*;
import ch.epfl.cs107.play.engine.actor.Background;
import ch.epfl.cs107.play.engine.actor.Foreground;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.signal.logic.And;
import ch.epfl.cs107.play.signal.logic.Logic;
import ch.epfl.cs107.play.signal.logic.Not;

import java.util.ArrayList;
import java.util.List;

/*
 *	Author:      Adam
 */
public class Maze extends ICoopArea implements Logic{
    private DialogHandler ICoop;
    private final Staff[] staffs = new Staff[2];
    private boolean isCreated = false;

    public Maze(DialogHandler ICoop) {
        super();
        this.ICoop = ICoop;
    }

    public boolean isOn(){
        if (!isCreated) return false;
        return new And(staffs[0], staffs[1]).isOn();
    }

    public boolean isOff(){
        if (!isCreated) return true;
        return new And(staffs[0], staffs[1]).isOff();
    }

    @Override
    protected void createArea() {
        createObjects();
        isCreated = true;
        super.createArea();
    }

    public String getTitle() {
        return "Maze";
    }

    @Override
    public DiscreteCoordinates getPlayerSpawnPosition(boolean element) {
        if (element) return new DiscreteCoordinates(3, 39);
        else return new DiscreteCoordinates(2, 39);
    }

    private void createObjects() {
        DiscreteCoordinates[] arrivalCoordinates = new DiscreteCoordinates[2];
        arrivalCoordinates[0] = new DiscreteCoordinates(4, 5);
        arrivalCoordinates[1] = new DiscreteCoordinates(14, 15);
        addActor(new Door("Arena", Logic.TRUE, arrivalCoordinates,this ,  new DiscreteCoordinates(19,6), new DiscreteCoordinates(19,7)));

        addActor(new Heart(this, new DiscreteCoordinates(15,18)));
        addActor(new Heart(this, new DiscreteCoordinates(16,19)));
        addActor(new Heart(this, new DiscreteCoordinates(14, 19)));
        addActor(new Heart(this, new DiscreteCoordinates(14, 17)));

        PressurePlate plate1= new PressurePlate(this, new DiscreteCoordinates(6,33));
        PressurePlate plate2 = new PressurePlate(this, new DiscreteCoordinates(9,25));
        addActor(plate1);
        addActor(plate2);

        for (int i=0; i<2; i++){
            addActor(new FireWall(this, Orientation.LEFT, new DiscreteCoordinates(6, 35+i), new Not(plate1)));
            addActor(new WaterWall(this, Orientation.LEFT, new DiscreteCoordinates(4, 35+i), Logic.TRUE));
        }
        for (int i=0; i<2; i++){
            addActor(new FireWall(this, Orientation.DOWN, new DiscreteCoordinates(2+i,34), Logic.TRUE));
            addActor(new WaterWall(this, Orientation.DOWN, new DiscreteCoordinates(5+i,24), Logic.TRUE));
        }
        addActor(new FireWall(this, Orientation.DOWN, new DiscreteCoordinates(8, 21), new Not(plate2)));
        addActor(new FireWall(this, Orientation.DOWN, new DiscreteCoordinates(13,4), Logic.TRUE));
        addActor(new WaterWall(this, Orientation.DOWN, new DiscreteCoordinates(8,4), Logic.TRUE));
        addActor(new Bomb(this,new DiscreteCoordinates(6,25)));


        addActor(new HellSkull(this, Orientation.RIGHT, new DiscreteCoordinates(12, 33)));
        addActor(new HellSkull(this, Orientation.RIGHT, new DiscreteCoordinates(12, 31)));
        addActor(new HellSkull(this, Orientation.RIGHT, new DiscreteCoordinates(12, 29)));
        addActor(new HellSkull(this, Orientation.RIGHT, new DiscreteCoordinates(12, 27)));
        addActor( new HellSkull(this, Orientation.RIGHT, new DiscreteCoordinates(12, 25)));
        addActor(new HellSkull(this, Orientation.RIGHT, new DiscreteCoordinates(10, 32)));
        addActor(new HellSkull(this, Orientation.RIGHT, new DiscreteCoordinates(10, 30)));
        addActor( new HellSkull(this, Orientation.RIGHT, new DiscreteCoordinates(10, 28)));
        addActor(new HellSkull(this, Orientation.RIGHT, new DiscreteCoordinates(10, 26)));

        addActor(new BombFoe(this, new DiscreteCoordinates(5, 15)));
        addActor(new BombFoe(this, new DiscreteCoordinates(6, 17)));
        addActor(new BombFoe(this, new DiscreteCoordinates(10, 17)));
        addActor(new BombFoe(this, new DiscreteCoordinates(5, 14)));

        staffs[0] = new Staff(this, new DiscreteCoordinates(8, 2), true);
        staffs[1] = new Staff(this, new DiscreteCoordinates(13, 2), false);
        addActor(staffs[0]);
        addActor(staffs[1]);


        addActor(new Rock(this, new DiscreteCoordinates(16,6)));
        addActor(new Rock(this, new DiscreteCoordinates(16,7)));

    }




}

