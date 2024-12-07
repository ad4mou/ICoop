package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.actor.AreaEntity;
import ch.epfl.cs107.play.areagame.actor.Interactor;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.RPGSprite;
import ch.epfl.cs107.play.engine.actor.Sprite;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.signal.logic.Logic;
import ch.epfl.cs107.play.window.Canvas;

import java.util.Collections;
import java.util.List;

/*
 *	Author:      Adam
 */
public abstract class ElementalWall extends AreaEntity implements ElementalEntity, Interactor {
    private boolean element;
    private Sprite[] wallSprites;
    private Logic active;
    private boolean isDestroyed = false ;
    private boolean isActivated = true;
    private boolean reActivate = false ;
    private boolean hasLeftArea = false;

    public ElementalWall(Area a, Orientation o, DiscreteCoordinates position, Logic active, String spriteName, boolean element) {
        super(a, o, position);
        this.active = active;
        this.element = element;
        wallSprites = RPGSprite.extractSprites (spriteName, 4, 1, 1, this,
                Vector.ZERO, 256, 256);

    }



    @Override
    public boolean element() {return element;}


    public void destroy() {isDestroyed = true;}

    public boolean isDestroyed() {return isDestroyed; }

    public boolean isActive() {return active.isOn();}

    public void desActivate() { isActivated = false ; }

    public void activate() { isActivated = true ; }

    public boolean isActivated() {return isActivated;}


    @Override
    public void update(float deltaTime) {
    }


    public void enterArea(Area area, DiscreteCoordinates position) {
        area.registerActor(this);
        setOwnerArea(area);
        setCurrentPosition(position.toVector());
    }

    public void leaveArea() {
        if (!hasLeftArea) {
            if (getOwnerArea() != null) {
                getOwnerArea().unregisterActor(this); // Unregister the actor
                setOwnerArea(null); // Clear the reference to the owner area
            }
            hasLeftArea = true;
        }
    }

    @Override
    public void draw(Canvas canvas) {
        if (isActivated) wallSprites[getOrientation().ordinal()].draw(canvas);
    }

    @Override
    public List<DiscreteCoordinates> getCurrentCells(){
        return Collections.singletonList(getCurrentMainCellCoordinates());
    }
    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction){
        if (v==null);
        else ((ICoopInteractionVisitor) v).interactWith (this, isCellInteraction );
    }

    @Override
    public boolean wantsViewInteraction(){ return false; }

    @Override
    public boolean wantsCellInteraction(){ return isActivated; }


    public List<DiscreteCoordinates> getFieldOfViewCells(){
        return Collections.singletonList (getCurrentMainCellCoordinates().jump(getOrientation().toVector()));
    }


    @Override
    public boolean isCellInteractable(){ return true;}


    @Override
    public boolean isViewInteractable(){ return false;}


    @Override
    public boolean takeCellSpace(){ return false; }






}



