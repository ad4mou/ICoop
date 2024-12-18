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
    private List<ICoopActor> actors = new ArrayList<>();
    private boolean isCreated = false;

    public void addActor(ICoopActor actor) {actors.add(actor);}

    public void resetActors(){actors.clear();}
    /**
     * Area specific callback to initialise the instance
     */
    protected void createArea(){
        registerActor(new Background(this));
        registerActor(new Foreground(this));
        isCreated = true;
        for (ICoopActor actor : actors) {
            actor.enterArea(this, actor.getCurrentMainCellCoordinates());
        }
    }

    public boolean isCreated() {return isCreated;}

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


    public Diamond getDiamond() {return null;}

}

