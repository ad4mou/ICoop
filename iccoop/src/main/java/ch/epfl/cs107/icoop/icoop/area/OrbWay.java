package ch.epfl.cs107.icoop.icoop.area;

import ch.epfl.cs107.play.engine.actor.Background;
import ch.epfl.cs107.play.engine.actor.Foreground;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Vector;

/*
 *	Author:      Adam
 */
public class OrbWay extends ICoopArea{

    // pense à rajouter coordonnées de spawn des deux persos.

    @Override
    public DiscreteCoordinates getPlayerSpawnPosition(boolean element) {
        if (element) return new DiscreteCoordinates(14, 6);
        else return new DiscreteCoordinates(13, 6);
    }

    @Override
    protected void createArea() {
        registerActor(new Background(this));
        registerActor(new Foreground(this));
    }
    public String getTitle() {
        return "OrbWay";
    }
}
