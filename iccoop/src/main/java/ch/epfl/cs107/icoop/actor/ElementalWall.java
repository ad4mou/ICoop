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

    /**
     * Constructs a new ElementalWall at the specified position with the given logic and elemental property.
     *
     * @param a           the area in which the wall exists
     * @param o           the orientation of the wall
     * @param position    the position of the wall in the area
     * @param active      the logic determining if the wall is active
     * @param spriteName  the name of the sprite used for rendering the wall
     * @param element     whether the wall has an elemental property
     */
    public ElementalWall(Area a, Orientation o, DiscreteCoordinates position, Logic active, String spriteName, boolean element) {
        super(a, o, position);
        this.active = active;
        this.element = element;
        isDestroyed = false;
        isActivated = true;
        wallSprites = RPGSprite.extractSprites (spriteName, 4, 1, 1, this,
                Vector.ZERO, 256, 256);

    }

    /**
     * Updates the state of the wall based on its activation logic and destruction state.
     * If the wall is destroyed, it leaves the area.
     *
     * @param deltaTime the time elapsed since the last update
     */
    @Override
    public void update(float deltaTime){
        if (isDestroyed) leaveArea();

        if (!active.isOn()) isActivated = false;
        else isActivated = true;

    }

    /**
     * Returns the elemental state of the wall.
     *
     * @return true if the wall has an elemental property, false otherwise
     */
    @Override
    public boolean element() {return element;}


    /**
     * Destroys the wall, marking it as destroyed.
     */
    public void destroy() {isDestroyed = true;}


    /**
     * Draws the wall sprite on the canvas if it is activated.
     *
     * @param canvas the canvas on which the wall is drawn
     */
    @Override
    public void draw(Canvas canvas) {
        if (isActivated) wallSprites[getOrientation().ordinal()].draw(canvas);
    }

    /**
     * Accepts interactions from an {@code AreaInteractionVisitor}. If the visitor is valid, it processes the interaction.
     *
     * @param v                the visitor interacting with this ElementalWall
     * @param isCellInteraction {@code true} if the interaction is cell-based, {@code false} otherwise
     */
    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction){
        if (v==null);
        else ((ICoopInteractionVisitor) v).interactWith (this, isCellInteraction );
    }


    /**
     * Returns the list of cells in the field of view for this wall.
     *
     * @return a list containing the current cell of the wall
     */
    public List<DiscreteCoordinates> getFieldOfViewCells(){
        return Collections.singletonList(getCurrentMainCellCoordinates());
    }

    /**
     * Determines if the wall wants to interact with view-based interactions.
     *
     * @return false since the wall doesn't interact with view-based interactions
     */
    @Override
    public boolean wantsViewInteraction(){ return false; }

    /**
     * Determines if the wall wants to interact with cell-based interactions.
     *
     * @return true if the wall is activated
     */
    @Override
    public boolean wantsCellInteraction(){ return isActivated; }


    /**
     * Determines if the wall is view-interactable.
     *
     * @return true since the wall can be interacted with via view
     */
    @Override
    public boolean isViewInteractable(){ return true;}


    /**
     * Determines if the wall takes up space in a cell.
     *
     * @return true if the wall is activated
     */
    @Override
    public boolean takeCellSpace(){ return isActivated; }






}



