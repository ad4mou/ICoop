package ch.epfl.cs107.icoop.icoop.area;

import ch.epfl.cs107.icoop.DialogHandler;
import ch.epfl.cs107.icoop.actor.*;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.Vector;

/*
 *	Author:      Adam
 */
public class Sanctum extends ICoopArea {
    private final DialogHandler ICoop;
    private Boss boss;


    /**
     * Constructor to initialize the Sanctum area with a given DialogHandler.
     *
     * @param ICoop The dialog handler responsible for managing dialogues in this area.
     */
    public Sanctum(DialogHandler ICoop) {
        super();
        this.ICoop = ICoop;
    }
    /**
     * Creates all the objects and actors in the Sanctum area, including the boss, HellSkulls, and hearts.
     */
    @Override
    protected void createArea() {
        createObjects();
        super.createArea();

    }

    /**
     * Returns the title of the area.
     *
     * @return the string "Sanctum" representing the title of the area.
     */
    public String getTitle() {
        return "Sanctum";
    }

    /**
     * This method is overridden to prevent any camera adjustments as the Sanctum area is small.
     *
     * @param positionPlayerA The position of player A.
     * @param positionPlayerB The position of player B.
     */
    @Override
    public void  setCameraScaleFactor(ICoopPlayer positionPlayerA, ICoopPlayer positionPlayerB) {}

    /**
     * Returns the spawn position for the player based on the element flag.
     * If the element is true, it returns one spawn position; otherwise, it returns another.
     *
     * @param element A boolean flag to differentiate between two players (true for one, false for the other).
     * @return the spawn coordinates for the player.
     */
    @Override
    public DiscreteCoordinates getPlayerSpawnPosition(boolean element) {
        if (element) return new DiscreteCoordinates(7, 1);
        else return new DiscreteCoordinates(8, 1);
    }
    /**
     * Returns the Diamond object that is associated with the boss.
     *
     * @return the Diamond object dropped by the boss.
     */
    @Override
    public Diamond getDiamond(){return boss.getDiamond();}
    /**
     * Creates all the Actors for this Area
     */
    private void createObjects() {
        boss = new Boss(this, new DiscreteCoordinates(7,10), ICoop);
        addActor(boss);

        addActor(new HellSkull(this, Orientation.DOWN, new DiscreteCoordinates(0,13)));
        addActor(new HellSkull(this, Orientation.DOWN, new DiscreteCoordinates(15,13)));

        for(int i = 0; i < 13; i+=2){
            addActor(new Heart(this, new DiscreteCoordinates(1+i, 14)));
        }


    }
}
