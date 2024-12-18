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

    /**
     * Constructor to initialize the Maze area with a given DialogHandler.
     *
     * @param ICoop The dialog handler responsible for managing dialogues in this area.
     */
    public Maze(DialogHandler ICoop) {
        super();
        this.ICoop = ICoop;
    }

    /**
     * Checks if the logical condition for the maze is activated.
     * The condition is activated only if both staffs are activated.
     *
     * @return true if the condition is activated, false otherwise.
     */
    public boolean isOn(){
        if (!isCreated()) return false;
        return new And(staffs[0], staffs[1]).isOn();
    }

    /**
     * Checks if the logical condition for the maze is deactivated.
     * The condition is deactivated if both staffs are not activated.
     *
     * @return true if the condition is deactivated, false otherwise.
     */
    public boolean isOff(){
        if (!isCreated()) return true;
        return new And(staffs[0], staffs[1]).isOff();
    }

    /**
     * Creates all the objects and actors specific to this area.
     * This method adds various interactive elements such as pressure plates, walls, enemies, and more.
     */
    @Override
    protected void createArea() {
        createObjects();
        super.createArea();
    }

    /**
     * Returns the title of the area.
     *
     * @return the string "Maze" representing the title of the area.
     */
    public String getTitle() {
        return "Maze";
    }

    /**
     * Returns the spawn position for the player based on the element flag.
     * If the element is true, it returns one spawn position; otherwise, it returns another.
     *
     * @param element A boolean flag to differentiate between two players (true for one, false for the other).
     * @return the spawn coordinates for the player.
     */
    @Override
    public DiscreteCoordinates getPlayerSpawnPosition(boolean element) {
        if (element) return new DiscreteCoordinates(3, 39);
        else return new DiscreteCoordinates(2, 39);
    }

    /**
     * Creates all the objects and actors in the maze, including pressure plates, walls, enemies, and staffs.
     */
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

