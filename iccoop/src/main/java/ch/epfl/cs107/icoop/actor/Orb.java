package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.DialogHandler;
import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.Animation;
import ch.epfl.cs107.play.engine.actor.Dialog;
import ch.epfl.cs107.play.engine.actor.RPGSprite;
import ch.epfl.cs107.play.engine.actor.Sprite;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.RegionOfInterest;
import ch.epfl.cs107.play.window.Canvas;

import java.util.Collections;
import java.util.List;

/*
 *	Author:      Adam
 */
public class Orb extends ElementalItem{

    private Animation animation;
    private final int ANIMATION_DURATION = 24;
    private final int ANIMATION_FRAMES = 6;
    private String element;
    private boolean hasLeftArea = false;
    private OrbType type;
    private DialogHandler ICoop;

    public enum OrbType{
        WATER (true , "orb_water_msg" , 0 ),
        FIRE ( false , "orb_fire_msg" , 64 );

        final boolean element;
        final String dialog;
        final int spriteYDelta;

        OrbType(boolean type, String dialog, int spriteYDelta) {
            this.element = type;
            this.dialog = dialog;
            this.spriteYDelta = spriteYDelta;
        }

    }


    public Orb(Area area, DiscreteCoordinates position, OrbType type, DialogHandler ICoop) {
        super(area, Orientation.UP, position, false, type.element);
        final Sprite[] sprites = new Sprite [ ANIMATION_FRAMES ];
        for ( int i = 0; i < ANIMATION_FRAMES ; i ++) {
            sprites [i] = new RPGSprite("icoop/orb", 1, 1, this ,
                    new RegionOfInterest(i * 32 , type.spriteYDelta , 32 , 32) );
        }
        animation = new Animation ( ANIMATION_DURATION / ANIMATION_FRAMES , sprites );
        this.type = type;
        this.ICoop = ICoop;
    }

    public void setDialog() { ICoop.publish(type.dialog); }

    public List<DiscreteCoordinates>  getCurrentCells(){
        return Collections.singletonList(getCurrentMainCellCoordinates());
    }


    //useless, might want to remove it at some point.
    public void element(boolean a){
        if (a){
            this.element = "Water";
        }
        else {
            this.element = "Fire";
        }
    }

    public void update(float deltaTime){animation.update(deltaTime);}

    public void draw(Canvas canvas){
        animation.draw(canvas);
    }
    public void enterArea(Area area, DiscreteCoordinates position) {
        area.registerActor(this);
        setOwnerArea(area);
        setCurrentPosition(position.toVector());
    }

    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction){
        if (v==null);
        else ((ICoopInteractionVisitor) v).interactWith (this, isCellInteraction );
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


}
