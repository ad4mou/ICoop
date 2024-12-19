package ch.epfl.cs107.icoop.icoop.area;

import ch.epfl.cs107.icoop.ICoopBehavior;
import ch.epfl.cs107.icoop.actor.*;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.engine.actor.Background;
import ch.epfl.cs107.play.engine.actor.Foreground;
import ch.epfl.cs107.play.io.FileSystem;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.window.Window;

import java.util.ArrayList;
import java.util.List;

/*
 *	Author:      Adam
 */
public abstract class ICoopArea extends Area {
    public final static float DEFAULT_SCALE_FACTOR = 13.f;
    private float cameraScaleFactor = DEFAULT_SCALE_FACTOR;
    private final List<ICoopActor> actors = new ArrayList<>();
    private boolean isCreated = false;

    /**
     * Adds a cooperative actor to the list of actors in this area.
     *
     * @param actor the actor to add. Non-null.
     */
    public void addActor(ICoopActor actor) {actors.add(actor);}

    /**
     * Clears the list of actors in this area.
     */
    public void resetActors(){actors.clear();}
    /**
     * Initializes the area by setting up background, foreground,
     * and adding actors to the area.
     * This method is called as part of the area's creation process.
     */
    protected void createArea(){
        registerActor(new Background(this));
        registerActor(new Foreground(this));
        isCreated = true;
        for (ICoopActor actor : actors) {
            actor.enterArea(this, actor.getCurrentMainCellCoordinates());
        }
    }

    /**
     * Checks if the area has been successfully created.
     *
     * @return true if the area is created, false otherwise.
     */
    public boolean isCreated() {return isCreated;}

    /**
     * Retrieves the spawn position for a player.
     * This method must be implemented by subclasses to specify the
     * spawn positions for players (e.g., blue or red).
     *
     * @param element true for the blue player, false for the red player.
     * @return the discrete coordinates representing the player's spawn position.
     */
    public abstract DiscreteCoordinates getPlayerSpawnPosition(boolean element);

    /**
     * Callback to initialise the instance of the area
     * @param window (Window): display context. Not null
     * @param fileSystem (FileSystem): given file system. Not null
     * @return true if the area is instantiated correctly, false otherwise
     */
    @Override
    public boolean begin(Window window, FileSystem fileSystem) {
        if (super.begin(window, fileSystem)) {
            resetActors();
            ICoopBehavior b = new ICoopBehavior(window, getTitle());
            setBehavior(b);
            b.createObstacles(this);
            createArea();
            return true;
        }
        return false;
    }

    /**
     * Getter for ICoop's scale factor
     * @return Scale factor in both the x-direction and the y-direction
     */
    @Override
    public final float getCameraScaleFactor() {
        return cameraScaleFactor;
    }

    /**
     * Returns the maximum of two float values.
     *
     * @param a the first value.
     * @param b the second value.
     * @return the greater of the two values.
     */
    public float max (float a, float b) {
        if (a < b) return b;
        else return a;
    }

    /**
     * Dynamically adjusts the camera's scale factor based on the positions of two players.
     * Ensures the camera adapts to the distance between players while maintaining a minimum scale.
     *
     * @param positionPlayerA the position of player A.
     * @param positionPlayerB the position of player B.
     */
    public void  setCameraScaleFactor(ICoopPlayer positionPlayerA, ICoopPlayer positionPlayerB) {
        Vector p1=positionPlayerA.getPosition();
        Vector p2=positionPlayerB.getPosition();
        float c = max(DEFAULT_SCALE_FACTOR, (float)(DEFAULT_SCALE_FACTOR * 0.75 + p1.sub(p2).getLength()/ 2));
        cameraScaleFactor = c;
    }

    /**
     * Indicates whether the view should remain centered on the area.
     *
     * @return true if the view is centered, false otherwise.
     */
    @Override
    public boolean isViewCentered () { return true ; }


    /**
     * Retrieves a diamond present in the area, if available.
     * This method can be overridden by subclasses to return specific objects.
     *
     * @return an instance of {@link Diamond}, or null if none exists.
     */
    public Diamond getDiamond() {return null;}

}

