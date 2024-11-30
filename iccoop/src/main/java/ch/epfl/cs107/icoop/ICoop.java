package ch.epfl.cs107.icoop;


import ch.epfl.cs107.icoop.actor.Door;
import ch.epfl.cs107.icoop.actor.ICoopPlayer;
import ch.epfl.cs107.icoop.icoop.area.ICoopArea;
import ch.epfl.cs107.icoop.icoop.area.OrbWay;
import ch.epfl.cs107.icoop.icoop.area.Spawn;
import ch.epfl.cs107.play.areagame.AreaGame;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.io.FileSystem;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.signal.logic.Logic;
import ch.epfl.cs107.play.window.Window;

import java.util.ArrayList;
import java.util.List;


public class ICoop extends AreaGame {

    private final String[] areas = {"Spawn","OrbWay"};
    private Area[] areasInAreaType;
    private ICoopPlayer player;
    private Door[] doors;
    private int areaIndex;

    /**
     * Add all the ICoop areas
     */
    private void createAreas() {
        areasInAreaType = new Area[2];
        areasInAreaType[0] = new Spawn();
        areasInAreaType[1] = new OrbWay();
        addArea(areasInAreaType[0]);
        addArea(areasInAreaType[1]);
    }

    public Area getArea(String areaName) {
        for( areaIndex = 0; areaIndex < areas.length; areaIndex++ ) {
            if (areas[areaIndex].equals(areaName)) {
                return areasInAreaType[areaIndex];
            }
            else return null;
        }
        return null;
    } // a verif

    /**
     * @param window (Window): display context. Not null
     * @param fileSystem (FileSystem): given file system. Not null
     * @return true if the game begins properly
     */
    @Override
    public boolean begin(Window window, FileSystem fileSystem) {
        if (super.begin(window, fileSystem)) {
            createAreas();
            areaIndex = 0;
            initArea(areas[areaIndex]);
            return true;
        }
        return false;
    }

    /**
     * @param //deltaTime elapsed time since last update, in seconds, non-negative
     */
     @Override
     public void update(float deltaTime) {
        super.update(deltaTime);
    }

    //@Override
    public void end() {

    }

    /**
     * return title of the class.
     */
    public String getTitle() {
        return "ICoop";
    }


    private void initArea(String areaKey) {
        ICoopArea area = (ICoopArea) setCurrentArea(areaKey, true);
        DiscreteCoordinates coords = area.getPlayerSpawnPosition(false);
        DiscreteCoordinates [] arrivalCoordinates = new DiscreteCoordinates[2];
        doors = new Door[3];

        // reste à faire le constructeur qui prend en paramètre toutes les coordonnees de la Door avec getCurrentCells().
        //Je pense aue c'est bon mais juste pour etre sur, c bien comme ca ou iol fallait faire d une autre manier ???

        arrivalCoordinates[0] = new DiscreteCoordinates(1,12); arrivalCoordinates[1] = new DiscreteCoordinates(1,5);

        List<DiscreteCoordinates> extraCells = new ArrayList<>();
        extraCells.add(new DiscreteCoordinates(19,16));
        doors[0] = new Door("OrbWay", Logic.TRUE, arrivalCoordinates, areasInAreaType[0],
                new DiscreteCoordinates(19,15), extraCells);

        extraCells.clear();
        extraCells.add(new DiscreteCoordinates(0,13)); extraCells.add(new DiscreteCoordinates(0,12));
        extraCells.add(new DiscreteCoordinates(0,11)); extraCells.add(new DiscreteCoordinates(0,10));
        arrivalCoordinates[0] = new DiscreteCoordinates(18,16); arrivalCoordinates[1] = new DiscreteCoordinates(18,15);
        doors[1] = new Door("Spawn", Logic.TRUE, arrivalCoordinates, areasInAreaType[1],
                new DiscreteCoordinates(0,14), extraCells);

        extraCells.clear();
        extraCells.add(new DiscreteCoordinates(0,7)); extraCells.add(new DiscreteCoordinates(0,6));
        extraCells.add(new DiscreteCoordinates(0,5)); extraCells.add(new DiscreteCoordinates(0,4));
        doors[2] = new Door( "Spawn", Logic.TRUE, arrivalCoordinates, areasInAreaType[1],
                                new DiscreteCoordinates(0,8), extraCells);

        player = new ICoopPlayer(area, Orientation.DOWN, coords, false);
        player.enterArea(area, coords);
    }

    /**
     * switches from one area to the other
     * the player is healed when moving to a new area
     */
    private void switchArea() {
        player.leaveArea();
        areaIndex = (areaIndex == 0) ? 1 : 0;
        ICoopArea currentArea = (ICoopArea) setCurrentArea(areas[areaIndex], false);
        player.enterArea(currentArea, currentArea.getPlayerSpawnPosition(false));
        player.strengthen();
    }

}


