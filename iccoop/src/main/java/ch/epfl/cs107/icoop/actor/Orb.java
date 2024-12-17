package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.DialogHandler;
import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.icoop.handler.ICoopInventory;
import ch.epfl.cs107.icoop.handler.ICoopItem;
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
        super(area, position, type.element);
        final Sprite[] sprites = new Sprite [ ANIMATION_FRAMES ];
        for ( int i = 0; i < ANIMATION_FRAMES ; i ++) {
            sprites [i] = new RPGSprite("icoop/orb", 1, 1, this ,
                    new RegionOfInterest(i * 32 , type.spriteYDelta , 32 , 32) );
        }
        animation = new Animation ( ANIMATION_DURATION / ANIMATION_FRAMES , sprites );
        this.type = type;
        this.ICoop = ICoop;
    }

    public void setDialog() {ICoop.publish(type.dialog);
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

    @Override
    public void collect(ICoopInventory inventory, boolean element) {
        if (element() == element) {
            if (element()) inventory.addPocketItem(ICoopItem.WATER_STAFF, 1);
            else inventory.addPocketItem(ICoopItem.FIRE_STAFF, 1);
            super.collect();
        }
    }




}
