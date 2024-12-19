package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.signal.logic.Logic;

/*
 *	Author:      Adam
 */
public class MainDoor extends Door{
    private boolean launchDialog = false;
    private int cooldown;
    private int cooldown2;
    private boolean isActive;
    private boolean dialogFinished;

    /**
     * Constructs a new MainDoor object with the specified key logic, area, and position.
     *
     * @param key The logic for opening the door, often linked to a key or condition.
     * @param belongingArea The area to which the door belongs.
     * @param mainCell The coordinates of the main cell where the door is located.
     */
    public MainDoor(Logic key, Area belongingArea, DiscreteCoordinates mainCell){
        super(null, key, null, belongingArea, mainCell );
        isActive = true;
        dialogFinished = false;
    }

    /**
     * Launches the dialog when the door is activated. This prevents further dialog interactions
     * until the dialog is finished.
     */
    public void launchDialog(){
        if (isActive) {
            launchDialog = true;
            isActive = false;
        }
    }

    /**
     * Marks the dialog as finished and allows the door to be interacted with again.
     */
    public void dialogDone(){
        launchDialog = false;
        dialogFinished = true;
        cooldown2 = 10;
    }

    /**
     * Checks if the dialog is currently being launched.
     *
     * @return True if the dialog is being launched, false otherwise.
     */
    public boolean isLaunchDialog(){ return launchDialog; }

    /**
     * Checks if the dialog has been finished.
     *
     * @return True if the dialog is finished, false otherwise.
     */
    public boolean isDialogFinished(){ return dialogFinished; }

    /**
     * Updates the state of the door. If the door is not active, it starts a cooldown period before
     * it becomes active again.
     *
     * @param deltaTime The time elapsed since the last update.
     */
    public void update(float deltaTime){
        if (!isActive) {
            cooldown--;
            if (cooldown <= 0)
                isActive = true;

        }
        if (dialogFinished){
            cooldown2--;
            if (cooldown2<=0)  dialogFinished = false;
        }

        super.update(deltaTime);
    }




    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction){
        if (v==null);
        else ((ICoopInteractionVisitor) v).interactWith(this, isCellInteraction);
    }

    /**
     * Starts the cooldown period, during which the door will not be active.
     */
    public void startCoolDown(){
        cooldown=10;

    }
}
