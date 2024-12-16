package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.math.DiscreteCoordinates;

public interface ICoopActor {

    void enterArea(Area area, DiscreteCoordinates position);

    DiscreteCoordinates getCurrentMainCellCoordinates();
}
