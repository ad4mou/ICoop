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

    /**
     * Enum representing the types of orbs in the game.
     */
    public enum OrbType{
        WATER (true , "orb_water_msg" , 0 ),
        FIRE ( false , "orb_fire_msg" , 64 );

        final boolean element;
        final String dialog;
        final int spriteYDelta;

        /**
         * Constructor for the OrbType enum.
         *
         * @param type Whether the orb is a water (true) or fire (false) element.
         * @param dialog  The message key for the orb's dialog.
         * @param spriteYDelta The y-offset in the sprite's texture sheet.
         */
        OrbType(boolean type, String dialog, int spriteYDelta) {
            this.element = type;
            this.dialog = dialog;
            this.spriteYDelta = spriteYDelta;
        }

    }





    /**
     * Creates a new Orb at the specified position and type.
     *
     * @param area     The area the orb belongs to (cannot be null).
     * @param position The position of the orb within the area (cannot be null).
     * @param element     The type of orb (either WATER or FIRE).
     * @param ICoop    The dialog handler for managing dialogs (cannot be null).
     */
    public Orb(Area area, DiscreteCoordinates position, boolean element, DialogHandler ICoop) {
        super(area, position, element);
        if(element) type = OrbType.WATER;
        else type = OrbType.FIRE;
        final Sprite[] sprites = new Sprite [ ANIMATION_FRAMES ];
        for ( int i = 0; i < ANIMATION_FRAMES ; i ++) {
            sprites [i] = new RPGSprite("icoop/orb", 1, 1, this ,
                    new RegionOfInterest(i * 32 , type.spriteYDelta , 32 , 32) );
        }
        animation = new Animation ( ANIMATION_DURATION / ANIMATION_FRAMES , sprites );
        this.ICoop = ICoop;
    }
    /**
     * Constructor for chest items(that do not need coordinates of their own
     * @param area of belonging
     */
    public Orb(Area area, boolean element){
        this(area, new DiscreteCoordinates(0,0), element, null);

    }
    /**
     * Sets the dialog for the orb based on its type.
     * The dialog is published via the DialogHandler.
     */
    public void setDialog() {
        if (ICoop !=null) ICoop.publish(type.dialog);
    }



    /**
     * Updates the orb's animation and its state.
     *
     * @param deltaTime The time elapsed since the last update.
     */
    public void update(float deltaTime){
        animation.update(deltaTime);
        super.update(deltaTime);
    }

    /**
     * Draws the orb's animation on the specified canvas.
     *
     * @param canvas The canvas on which to draw the orb's animation (cannot be null).
     */
    public void draw(Canvas canvas){
        animation.draw(canvas);
    }



    /**
     * Accepts an interaction from an {@link AreaInteractionVisitor}.
     * This method handles interactions with other entities in the game.
     *
     * @param v                The visitor interacting with the orb (cannot be null).
     * @param isCellInteraction A boolean indicating whether the interaction is cell-based.
     */
    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction){
        if (v==null);
        else ((ICoopInteractionVisitor) v).interactWith (this, isCellInteraction );
    }

    /**
     * Collects the orb and adds the corresponding item to the inventory.
     *
     * @param inventory The player's inventory (cannot be null).
     * @param element   A boolean indicating whether the element matches the orb's type.
     */
    @Override
    public void collect(ICoopPlayer player, ICoopInventory inventory, boolean element) {
        if (element() == element) {
            if (element()) inventory.addPocketItem(ICoopItem.WATER_ORB, 1);
            else inventory.addPocketItem(ICoopItem.FIRE_ORB, 1);
            super.collect();
        }
    }




}
