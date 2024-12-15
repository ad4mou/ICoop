package ch.epfl.cs107.icoop;


import ch.epfl.cs107.icoop.actor.*;
import ch.epfl.cs107.icoop.icoop.area.*;
import ch.epfl.cs107.play.areagame.AreaGame;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.engine.Game;
import ch.epfl.cs107.play.engine.actor.Actor;
import ch.epfl.cs107.play.engine.actor.Dialog;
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

import java.util.ArrayList;
import java.util.List;

import static ch.epfl.cs107.Play.*;


public final class ICoop extends AreaGame implements DialogHandler{

    private final String[] areas = {"Spawn","OrbWay","Maze"};
    private ICoopPlayer player;
    private ICoopPlayer player2;
    private Actor cOM;
    private Dialog dialog = null;



    /**
     * Add all the ICoop areas
     */
    private void createAreas() {
        Maze maze = new Maze((DialogHandler)this);
        Arena arena = new Arena();
        addArea(new OrbWay((DialogHandler)this));
        addArea(new Spawn((DialogHandler)this, (Logic) maze, (Logic) arena));
        addArea(maze);
        addArea(arena );
    }



    /**
     * @param window (Window): display context. Not null
     * @param fileSystem (FileSystem): given file system. Not null
     * @return true if the game begins properly
     */

    @Override
    public boolean begin(Window window, FileSystem fileSystem) {
        if (super.begin(window, fileSystem)) {
            Spawn.welcome = false;
            createAreas();
            initArea();
            centerCamera(cOM);
            return true;
        }
        return false;

    }

    /**
     * @param deltaTime: elapsed time since last update, in seconds, non-negative
     */
     @Override
     public void update(float deltaTime) {
         Keyboard keyboard = getCurrentArea().getKeyboard();
         if (dialog != null) {
             getCurrentArea().draw(getWindow());
             dialog.draw(getWindow());
             if (keyboard.get(KeyBindings.NEXT_DIALOG).isPressed()) dialog.update(deltaTime);
             if (dialog.isCompleted()) dialog= null;
         }else {
             Spawn.beginningDialog();


             if (keyboard.get(KeyBindings.RESET_GAME).isDown()) {
                 resetGame();
             }
             if (keyboard.get(KeyBindings.RESET_AREA).isDown()) {
                 resetArea();
             }
             Door passingDoor;
             if (player.changeArea()) {
                 passingDoor = player.getPassingDoor();
                 changeArea(passingDoor.getArrivalArea(), passingDoor.getArrivalCoordinates(false), passingDoor.getArrivalCoordinates(true));
             } else if (player2.changeArea()) {
                 passingDoor = player2.getPassingDoor();
                 changeArea(passingDoor.getArrivalArea(), passingDoor.getArrivalCoordinates(false), passingDoor.getArrivalCoordinates(true));
             }

             // Je viens de me rendre compte que toute cette partie pour faire leaveArea() les objets, on peut la mettre dans
             // chacun de leur update() au lieu de tout mettre ici. A FAIRE !
             ICoopArea area = (ICoopArea) getCurrentArea();
             ArrayList <Explosif> bombs = player.getCreatedBombs();
             bombs.addAll(player2.getCreatedBombs());
             List<BombFoe> bombFoes = area.getBombFoes();
             bombs.add(area.getBombs());
             List<Rocher> rocks = area.getRocks();
             ArrayList<ICoopCollectable> collectables = area.getCollectables();
             ArrayList <ElementalWall> walls = area.getWalls();
             List<Staff> staffs = area.getStaffs();

            if (rocks !=null){
                for (Rocher rock : rocks) {
                    if (rock.isDestroyed()) rock.leaveArea();
                }
            }

             if (bombFoes!=null) {
                 for (BombFoe bombFoe : bombFoes) {
                     bombs.addAll(bombFoe.getCreatedBombs());
                 }
             }

             for (Explosif bomb : bombs) {
                 if (bomb != null) if ((bomb.hasExploded())||(bomb.isCollected())) {
                     bomb.leaveArea();
                 }
             }

             for (ICoopCollectable collectable : collectables) {
                     if (collectable.isCollected()) collectable.leaveArea();
             }
             if (walls!=null){
                 for (ElementalWall wall : walls) {
                     if (wall.isDestroyed()) {
                         wall.leaveArea();
                     }
                     else {
                        if (!wall.isActive()) wall.desActivate();
                        else wall.activate();
                    }
                 }

             }
             centerCamera(cOM);



             if (player.isDead())  resetArea();
             if (player2.isDead()) resetArea();
             area.setCameraScaleFactor(player, player2);
             super.update(deltaTime);
         }

    }

    @Override
    public void end() {}


    /**
     * return title of the class.
     */
    public String getTitle() {
        return "ICoop";
    }

    public DialogHandler getDialogHandler() {return (DialogHandler) this;}

    /**
     * Starts the area, creates the players.
     */
    private void initArea() {
        ICoopArea area = (ICoopArea) setCurrentArea("Spawn", true);

        player = new ICoopPlayer(area, Orientation.DOWN, area.getPlayerSpawnPosition(false) , false);
        player2 = new ICoopPlayer(area, Orientation.DOWN, area.getPlayerSpawnPosition(true), true);

        cOM = new CenterOfMass(player,player2);
        area.setCameraScaleFactor(player,player2);

        player.enterArea(area, area.getPlayerSpawnPosition(false));
        player2.enterArea(area, area.getPlayerSpawnPosition(true));



    }


    /**
     *
     * @param areaKey : is the destination area
     * @param playerSpawnPosition: is the position where player1 should spawn
     * @param player2SpawnPosition: is the position where player 2 should spawn
     * Changes Area, usually when a door is passed.
     */
    private void changeArea(String areaKey, DiscreteCoordinates playerSpawnPosition, DiscreteCoordinates player2SpawnPosition) {
        player.leaveArea(); player2.leaveArea();

        ICoopArea currentArea = (ICoopArea) setCurrentArea(areaKey, false);
        player.enterArea(currentArea, playerSpawnPosition);
        player2.enterArea(currentArea, player2SpawnPosition);
    }


    /**
     *
     * @param CenterOfMass Centers the camera in the middle of the 2 players.
     */

    public void centerCamera(Actor CenterOfMass) {
        getCurrentArea().setViewCandidate(CenterOfMass);
    }

    /**
     * restarts the Game.
     */
    public void resetGame(){
        begin(getWindow(),getFileSystem());
    }

    /**
     * resets the current area
     */
    public void resetArea() {
        ICoopArea area = (ICoopArea) getCurrentArea();

        area.begin(getWindow(), getFileSystem());

        player.enterArea(area, area.getPlayerSpawnPosition(false));
        player2.enterArea(area, area.getPlayerSpawnPosition(true));
        player.resetOrientation();
        player2.resetOrientation();
        player.resetHealth();
        player2.resetHealth();

        centerCamera(cOM);


    }

    public void setDialog(Dialog dialog) {
        this.dialog = dialog;
    }

    @Override
    public void publish(String dialog) {
        this.dialog = new Dialog(dialog);
    }
}


