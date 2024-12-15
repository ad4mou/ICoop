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
    public MainDoor(Logic key, Area belongingArea, DiscreteCoordinates mainCell){
        super(null, key, null, belongingArea, mainCell );
        isActive = true;
    }

    public void launchDialog(){
        if (isActive) {
            launchDialog = true;
            isActive = false;
        }
    }

    public void dialogDone(){ launchDialog = false;}

    public boolean isLaunchDialog(){ return launchDialog; }


    public void update(float deltaTime){
        if (!isActive) {
            cooldown--;
            if (cooldown <= 0) isActive = true;
        }
        super.update(deltaTime);
    }


    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction){
        if (v==null);
        else ((ICoopInteractionVisitor) v).interactWith(this, isCellInteraction);
    }

    public void startCoolDown(){
        cooldown=10;

    }
}
