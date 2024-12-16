package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.Animation;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.window.Canvas;

/*
 *	Author:      Adam
 */
public class Heart extends ICoopCollectable{
    private Animation animation;
    private final int ANIMATION_DURATION = 24;
    private int cooldown;

    public Heart(Area area, DiscreteCoordinates position){
        super(area, Orientation.DOWN, position);
        animation = new Animation ("icoop/heart", 4, 1, 1, this , 16 , 16 ,
                ANIMATION_DURATION /4 , true );
        cooldown = 2;
    }

    public void update(float deltaTime){
        animation.update(deltaTime);
        super.update(deltaTime);
    }

    public void draw(Canvas canvas){
        animation.draw(canvas);
    }

    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction){
        if (v==null);
        else ((ICoopInteractionVisitor) v).interactWith (this, isCellInteraction );
    }




}
