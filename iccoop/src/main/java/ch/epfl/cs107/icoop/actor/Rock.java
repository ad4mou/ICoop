package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.Sprite;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.window.Canvas;

import java.util.Collections;
import java.util.List;

/*
 *	Author:      Adam
 */
public class Rock extends Obstacle{
    //Masking the super class sprite to avoid unnecessary getters and setters
    private Sprite sprite;
    private boolean isDestroyed = false;

    public Rock(Area area, DiscreteCoordinates coords){
        super(area, coords);
        sprite = new Sprite("rock.1", 1.f, 1.f, this);
    }

    public void update(float deltaTime){
        if (isDestroyed) leaveArea();
    }

    @Override
    public void draw(Canvas canvas){
        if (!isDestroyed) sprite.draw(canvas);
    }


    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        ((ICoopInteractionVisitor)v).interactWith (this, isCellInteraction);
    }

    public void destroy() {isDestroyed = true;}



    @Override
    public boolean isViewInteractable(){ return true;}
}






