package ch.epfl.cs107.icoop;


import ch.epfl.cs107.icoop.actor.*;
import ch.epfl.cs107.icoop.icoop.area.ICoopArea;
import ch.epfl.cs107.icoop.icoop.area.OrbWay;
import ch.epfl.cs107.icoop.icoop.area.Spawn;
import ch.epfl.cs107.play.areagame.AreaGame;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.engine.Game;
import ch.epfl.cs107.play.engine.actor.Actor;
import ch.epfl.cs107.play.engine.actor.Entity;
import ch.epfl.cs107.play.io.DefaultFileSystem;
import ch.epfl.cs107.play.io.FileSystem;
import ch.epfl.cs107.play.io.ResourceFileSystem;
import ch.epfl.cs107.play.io.ResourcePath;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.Positionable;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.signal.logic.Logic;
import ch.epfl.cs107.play.window.Keyboard;
import ch.epfl.cs107.play.window.Window;
import ch.epfl.cs107.play.window.swing.SwingWindow;

import java.util.List;

import static ch.epfl.cs107.Play.*;


public final class ICoop extends AreaGame {

    private final String[] areas = {"Spawn","OrbWay"};
    private Area[] areasInAreaType;
    private ICoopPlayer player;
    private ICoopPlayer player2;
    private Door[] doors;
    private int areaIndex;
    private Actor cOM;
    private Rocher rock;
    private Explosif bomb;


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



    /**
     * @param window (Window): display context. Not null
     * @param fileSystem (FileSystem): given file system. Not null
     * @return true if the game begins properly
     */
    @Override
    public boolean begin(Window window, FileSystem fileSystem) {
        if (super.begin(window, fileSystem)) {
            createAreas();
            initArea();
            centerCamera(cOM);
            return true;


        }
        return false;

    }

    /**
     * @param //deltaTime elapsed time since last update, in seconds, non-negative
     */
     @Override
     public void update(float deltaTime) {
         Keyboard keyboard = getCurrentArea().getKeyboard();

         if (keyboard.get(KeyBindings.RESET_GAME).isDown()){
             resetGame();

         }
         if (keyboard.get(KeyBindings.RESET_AREA).isDown()){
             resetArea();
         }


         Door passingDoor;
         if (player.changeArea()){
             passingDoor = player.getPassingDoor();
             changeArea(passingDoor.getArrivalArea(), passingDoor.getArrivalCoordinates(false), passingDoor.getArrivalCoordinates(true));
         }
         else if (player2.changeArea()) {
            passingDoor = player2.getPassingDoor();
            changeArea(passingDoor.getArrivalArea(), passingDoor.getArrivalCoordinates(false), passingDoor.getArrivalCoordinates(true));
         }

         if (bomb.hasExploded()){bomb.leaveArea();}
         if (rock.isDestroyed()){ rock.leaveArea();}

         ICoopArea area = (ICoopArea) getCurrentArea();
         area.setCameraScaleFactor(player,player2);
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


    private void initArea() {
        ICoopArea area = (ICoopArea) setCurrentArea("Spawn", true);

        DiscreteCoordinates[] arrivalCoordinates = new DiscreteCoordinates[2];
        doors = new Door[3];

        arrivalCoordinates[0] = new DiscreteCoordinates(1, 12);
        arrivalCoordinates[1] = new DiscreteCoordinates(1, 5);
        doors[0] = new Door("OrbWay", Logic.TRUE, arrivalCoordinates, areasInAreaType[0],
                new DiscreteCoordinates(19, 15),new DiscreteCoordinates(19,16) );

        DiscreteCoordinates[] arrivalCoordinates2 = new DiscreteCoordinates[2];
        arrivalCoordinates2[0] = new DiscreteCoordinates(18, 16);
        arrivalCoordinates2[1] = new DiscreteCoordinates(18, 15);
        doors[1] = new Door("Spawn", Logic.TRUE, arrivalCoordinates2, areasInAreaType[1],
                new DiscreteCoordinates(0, 14),new DiscreteCoordinates(0, 13), new DiscreteCoordinates(0,12),
                new DiscreteCoordinates(0,11), new DiscreteCoordinates(0,10));

        doors[2] = new Door("Spawn", Logic.TRUE, arrivalCoordinates2, areasInAreaType[1],
                new DiscreteCoordinates(0, 8),  new DiscreteCoordinates(0,7), new DiscreteCoordinates(0,6),
                new DiscreteCoordinates(0,5), new DiscreteCoordinates(0,4));

        doors[0].enterArea(doors[0].getBelongingArea(), doors[0].getCurrentMainCellCoordinates());

        DiscreteCoordinates [] coords = new DiscreteCoordinates[2];
        coords [0] =area.getPlayerSpawnPosition(false);  coords [1] = area.getPlayerSpawnPosition(true);

        player = new ICoopPlayer(area, Orientation.DOWN, coords[0] , false);
        player2 = new ICoopPlayer(area, Orientation.DOWN, coords[1], true);



        cOM = new CenterOfMass(player,player2);
        area.setCameraScaleFactor(player,player2);

        DiscreteCoordinates coordonne = new DiscreteCoordinates(11,10);
        DiscreteCoordinates coordonne2 = new DiscreteCoordinates(10,10);
        bomb = new Explosif(area,Orientation.DOWN,coordonne, 50);
        rock = new Rocher(area, Orientation.DOWN, coordonne2 );
        bomb.enterArea(getCurrentArea(),coordonne);
        rock.enterArea(getCurrentArea(),coordonne2);
        //We make the players enter the area after the objects so that their animation
        // has precedence of the objects;
        player.enterArea(area, coords[0]);
        player2.enterArea(area, coords[1]);


    }


    private void changeArea(String areaKey, DiscreteCoordinates playerSpawnPosition, DiscreteCoordinates player2SpawnPosition) {
        player.leaveArea();
        player2.leaveArea();
        ICoopArea currentArea = (ICoopArea) setCurrentArea(areaKey, true);
        for (Door door : doors) {
            if (door.getBelongingArea().equals(currentArea)){
                door.enterArea(currentArea, door.getCurrentMainCellCoordinates());
            }
        }
        player.enterArea(currentArea, playerSpawnPosition);
        player2.enterArea(currentArea, player2SpawnPosition);
    }
    public void centerCamera(Actor CenterOfMass) {
        getCurrentArea().setViewCandidate(CenterOfMass);
    }
    public void resetGame(){
        begin(getWindow(),getFileSystem());
        }
    public void resetArea(){
        ICoopArea area = (ICoopArea) getCurrentArea();
        DiscreteCoordinates[] coords = new DiscreteCoordinates[2];
        coords[0] = area.getPlayerSpawnPosition(false);
        coords[1] = area.getPlayerSpawnPosition(true);

        player.leaveArea();
        player2.leaveArea();
        area.begin(getWindow(),getFileSystem());

        player.enterArea(area, coords[0]);
        player2.enterArea(area, coords[1]);

        if (getCurrentArea().equals(areasInAreaType[0])){
            if (!bomb.hasExploded()) {
                bomb.leaveArea();
                DiscreteCoordinates bombPosition = new DiscreteCoordinates(11, 10);
                bomb.enterArea(area, bombPosition);
            }else {
                DiscreteCoordinates coordonne = new DiscreteCoordinates(11,10);
                bomb = new Explosif(area,Orientation.DOWN,coordonne, 50);
                bomb.enterArea(getCurrentArea(),coordonne);
            }
            if (!rock.isDestroyed()) {
                rock.leaveArea();
                DiscreteCoordinates rockPosition = new DiscreteCoordinates(10, 10);
                rock.enterArea(area, rockPosition);
            }else {
                DiscreteCoordinates coordonne2 = new DiscreteCoordinates(10,10);
                rock = new Rocher(area, Orientation.DOWN, coordonne2 );
                rock.enterArea(getCurrentArea(),coordonne2);
            }
        }
        centerCamera(cOM);


    }


}


