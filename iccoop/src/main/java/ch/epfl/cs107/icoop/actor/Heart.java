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

    /**
     * Constructs a Heart entity at the specified position in the given area.
     * The Heart is animated and has a cooldown before it can be interacted with again.
     *
     * @param area The area where the Heart will be placed.
     * @param position The position of the Heart in the area.
     */
    public Heart(Area area, DiscreteCoordinates position){
        super(area, position);
        animation = new Animation ("icoop/heart", 4, 1, 1, this , 16 , 16 ,
                ANIMATION_DURATION /4 , true );
        cooldown = 2;
    }

    /**
     * Updates the Heart's animation and handles any interactions with other entities.
     *
     * @param deltaTime The time elapsed since the last update.
     */
    public void update(float deltaTime){
        animation.update(deltaTime);
        super.update(deltaTime);
    }

    /**
     * Draws the Heart on the canvas with its current animation frame.
     *
     * @param canvas The canvas on which to draw the Heart.
     */
    public void draw(Canvas canvas){
        animation.draw(canvas);
    }

    /**
     * Accepts an interaction from another entity, allowing the Heart to interact with it.
     * This method delegates the interaction to the appropriate interaction handler.
     *
     * @param v The visitor that handles the interaction.
     * @param isCellInteraction Whether the interaction is a cell-based interaction.
     */
    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction){
        if (v==null);
        else ((ICoopInteractionVisitor) v).interactWith (this, isCellInteraction );
    }




}
