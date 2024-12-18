package ch.epfl.cs107.icoop;


import ch.epfl.cs107.icoop.actor.*;
import ch.epfl.cs107.icoop.handler.ICoopInventory;
import ch.epfl.cs107.icoop.handler.ICoopItem;
import ch.epfl.cs107.icoop.icoop.area.*;
import ch.epfl.cs107.play.areagame.AreaGame;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.Inventory;
import ch.epfl.cs107.play.engine.actor.Actor;
import ch.epfl.cs107.play.engine.actor.Dialog;
import ch.epfl.cs107.play.io.FileSystem;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.signal.logic.Logic;
import ch.epfl.cs107.play.window.Keyboard;
import ch.epfl.cs107.play.window.Window;

import java.util.ArrayList;
import java.util.List;

import static ch.epfl.cs107.icoop.icoop.area.Spawn.won;


public final class ICoop extends AreaGame implements DialogHandler{

    private final String[] areas = {"Spawn","OrbWay","Maze"};
    private ICoopPlayer player;
    private ICoopPlayer player2;
    private Actor cOM;
    private Dialog dialog = null;
    private ICoopInventory p1;
    private ICoopInventory p2;




    /**
     * Add all the ICoop areas
     */
    private void createAreas() {
        OrbWay orbway = new OrbWay((DialogHandler)this);
        Maze maze = new Maze((DialogHandler)this);
        Arena arena = new Arena();

        addArea(new Spawn(this, maze,  arena, orbway));
        addArea(orbway);
        addArea(maze);
        addArea(arena );
        addArea(new SanctumEntrance(this));
        addArea(new Sanctum(this));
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
         if (keyboard.get(KeyBindings.PAUSE_GAME).isPressed()) publish("pause");
         if (dialog != null) {
             getCurrentArea().draw(getWindow());
             dialog.draw(getWindow());
             if (keyboard.get(KeyBindings.NEXT_DIALOG).isPressed()) dialog.update(deltaTime);

             if (dialog.isCompleted()) {
                 dialog = null;
             }

         } else {
             Spawn.beginningDialog();

             if (keyboard.get(KeyBindings.RESET_GAME).isPressed()) resetGame();
             if (keyboard.get(KeyBindings.RESET_AREA).isPressed()) resetArea();


             if (player.isDead()) { resetArea();}
             if (player2.isDead()) {resetArea();}


             Door passingDoor;
             if (player.changeArea()) {
                 passingDoor = player.getPassingDoor();
                 changeArea(passingDoor.getArrivalArea(), passingDoor.getArrivalCoordinates(false), passingDoor.getArrivalCoordinates(true));
             } else if (player2.changeArea()) {
                 passingDoor = player2.getPassingDoor();
                 changeArea(passingDoor.getArrivalArea(), passingDoor.getArrivalCoordinates(false), passingDoor.getArrivalCoordinates(true));
             }
             Diamond diamond = ((ICoopArea) getCurrentArea()).getDiamond();
             if (diamond!=null && diamond.isCollected()) gameEnd();

             if ((getCurrentArea() instanceof SanctumEntrance)&&(((SanctumEntrance) getCurrentArea()).isOn())) SanctumEntrance.chestDialog();


             centerCamera(cOM);
             ((ICoopArea) getCurrentArea()).setCameraScaleFactor(player, player2);
             super.update(deltaTime);
             end();
         }
    }
    /**
     * Ends the game.
     */
    @Override
    public void end() {
    }

    /**
     * Terminates the game and exits the application.
     */
    public void gameEnd(){
        System.exit(0);
    }


    /**
     * return title of the class.
     */
    public String getTitle() {
        return "ICoop";
    }

    /**
     * Starts the area, creates the players.
     */
    private void initArea() {
        ICoopArea area = (ICoopArea) setCurrentArea("Spawn", true);

        player = new ICoopPlayer(area, Orientation.DOWN, area.getPlayerSpawnPosition(false) , false);
        p1 = player.getStartInventory().clone();
        player2 = new ICoopPlayer(area, Orientation.DOWN, area.getPlayerSpawnPosition(true), true);
        p2 = player2.getStartInventory().clone();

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
        ICoopArea currentArea= (ICoopArea) setCurrentArea(areaKey, false);
        player.enterArea(currentArea, playerSpawnPosition);
        p1 = player.getInventory().clone();

        player2.enterArea(currentArea, player2SpawnPosition);
        p2 = player2.getInventory().clone();
        if (areaKey.equals("Arena")) publish("life_for_life");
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

        //Dying in Sanctum makes us Respawn in SanctumEntrance and we lose all our picked up items
        if (area instanceof Sanctum) {
            area = (ICoopArea)setCurrentArea("SanctumEntrance", true);
            p1 = player.getStartInventory().clone();
            p2 = player2.getStartInventory().clone();
        }

        player.enterArea(area, area.getPlayerSpawnPosition(false));
        player2.enterArea(area, area.getPlayerSpawnPosition(true));

        player.setInventory(p1);
        player2.setInventory(p2);

        player.resetOrientation();
        player2.resetOrientation();

        player.resetHealth();
        player2.resetHealth();

    }

    /**
     * Sets the current dialog to be displayed.
     *
     * @param dialog (Dialog): the dialog to be displayed.
     */
    public void setDialog(Dialog dialog) {
        this.dialog = dialog;
    }


    /**
     * Publishes a dialog to the dialog handler.
     *
     * @param dialog (String): the dialog text to be displayed.
     */
    @Override
    public void publish(String dialog) {
        this.dialog = new Dialog(dialog);
    }
}


