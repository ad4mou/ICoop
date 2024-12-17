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
            dialogFinished = false;
        }
    }

    /**
     * Marks the dialog as finished and allows the door to be interacted with again.
     */
    public void dialogDone(){
        launchDialog = false;
        dialogFinished = true;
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
            if (cooldown <= 0) isActive = true;
        }
        super.update(deltaTime);
    }


    /**
     * Accepts interaction from an {@link AreaInteractionVisitor} and delegates the interaction
     * to the appropriate method in the {@link ICoopInteractionVisitor}.
     *
     * @param v The visitor that is interacting with the door.
     * @param isCellInteraction Whether the interaction is happening within the same cell.
     */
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
