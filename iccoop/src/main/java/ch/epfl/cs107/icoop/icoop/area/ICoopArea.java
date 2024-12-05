package ch.epfl.cs107.icoop.icoop.area;

import ch.epfl.cs107.icoop.ICoopBehavior;
import ch.epfl.cs107.icoop.actor.Door;
import ch.epfl.cs107.icoop.actor.Explosif;
import ch.epfl.cs107.icoop.actor.ICoopPlayer;
import ch.epfl.cs107.icoop.actor.Rocher;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.io.FileSystem;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.window.Window;

/*
 *	Author:      Adam
 */
public abstract class ICoopArea extends Area {
    public final static float DEFAULT_SCALE_FACTOR = 13.f;
    private float cameraScaleFactor = DEFAULT_SCALE_FACTOR;

    /**
     * Area specific callback to initialise the instance
     */
    protected abstract void createArea();

    /**
     * @param element: True if for Blue Player and False for Red Player
     * @return the spawn position of the player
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
            setBehavior(new ICoopBehavior(window, getTitle()));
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

    public float max (float a, float b) {
        if (a < b) return b;
        else return a;
    }

    public void  setCameraScaleFactor(ICoopPlayer positionPlayerA, ICoopPlayer positionPlayerB) {
        Vector p1=positionPlayerA.getPosition();
        Vector p2=positionPlayerB.getPosition();
        float c = max(DEFAULT_SCALE_FACTOR, (float)(DEFAULT_SCALE_FACTOR * 0.75 + p1.sub(p2).getLength()/ 2));
        cameraScaleFactor = c;
    }

    @Override
    public boolean isViewCentered () { return true ; }


    /**
     * @return the Bombs in this area (To adapt if we have more than one bomb)
     */
    public abstract Explosif getBombs();


    /**
     * @return the Rocks in this area (To adapt if we have more than one rock)
     */
    public abstract Rocher getRocks();


}

