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
public abstract class ElementalWall extends ICoopEntity implements ElementalEntity, Interactor {
    private boolean element;
    private Sprite[] wallSprites;
    private Logic active;
    private boolean isDestroyed;
    private boolean isActivated;

    public ElementalWall(Area a, Orientation o, DiscreteCoordinates position, Logic active, String spriteName, boolean element) {
        super(a, o, position);
        this.active = active;
        this.element = element;
        isDestroyed = false;
        isActivated = true;
        wallSprites = RPGSprite.extractSprites (spriteName, 4, 1, 1, this,
                Vector.ZERO, 256, 256);

    }

    @Override
    public void update(float deltaTime){
        if (isDestroyed) leaveArea();

        if (!active.isOn()) isActivated = false;
        else isActivated = true;

    }

    @Override
    public boolean element() {return element;}


    public void destroy() {isDestroyed = true;}


    @Override
    public void draw(Canvas canvas) {
        if (isActivated) wallSprites[getOrientation().ordinal()].draw(canvas);
    }

    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction){
        if (v==null);
        else ((ICoopInteractionVisitor) v).interactWith (this, isCellInteraction );
    }


    public List<DiscreteCoordinates> getFieldOfViewCells(){
        return Collections.singletonList(getCurrentMainCellCoordinates());
    }

    @Override
    public boolean wantsViewInteraction(){ return false; }

    @Override
    public boolean wantsCellInteraction(){ return isActivated; }


    @Override
    public boolean isViewInteractable(){ return true;}


    @Override
    public boolean takeCellSpace(){ return isActivated; }






}



