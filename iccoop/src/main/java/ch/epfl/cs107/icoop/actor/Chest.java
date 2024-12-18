package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.Animation;
import ch.epfl.cs107.play.engine.actor.RPGSprite;
import ch.epfl.cs107.play.engine.actor.Sprite;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.RegionOfInterest;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.signal.logic.Logic;
import ch.epfl.cs107.play.window.Canvas;

import java.util.ArrayList;
import java.util.List;

public class Chest extends ICoopEntity implements Interactable, Logic {

    private boolean isOpen = false;
    private Animation animation;
    private Animation vanishing;
    private final int ANIMATION_DURATION = 24;
    private List<ICoopCollectable> items = new ArrayList<>();
    /**
     * Constructs a new Chest object.
     *
     * @param area  the area where the chest is placed
     * @param coords the initial coordinates of the chest
     */
    public Chest(Area area, DiscreteCoordinates coords,ICoopCollectable ... items) {
        super(area, Orientation.DOWN, coords);
        this.items.addAll(List.of(items));
        vanishing = new Animation("icoop/vanish", 7, 1, 1, this , 32, 32,
                ANIMATION_DURATION/7, false);
        Sprite[] sprites = {new Sprite("icoop/Chest1",1,1,this),new Sprite("icoop/Chest2",1,1,this)};
        animation = new Animation (ANIMATION_DURATION/2 , sprites, false);
    }
    public Chest(Chest other){
        this(other.getOwnerArea(), other.getCurrentMainCellCoordinates(), other.getItems().toArray(new ICoopCollectable[0]));
    }

    public boolean isOn() {return isOpen;}
    public boolean isOff() {return !isOpen;}
    /**
     * Updates the chest's state, including the animation based on its open/closed status.
     *
     * @param deltaTime the time in seconds since the last update
     */
    @Override
    public void update(float deltaTime) {
        if (isOpen){
            animation.update(deltaTime);
            if (animation.isCompleted()) {
                animation = vanishing;
                if (animation.isCompleted())
                    leaveArea();
            }
        }

    }

    /**
     * Opens the chest, changing its animation to the open state.
     */
    public void open() {isOpen = true;}

   public Chest clone(){ return new Chest(this);}

    public void setPosition(DiscreteCoordinates position){
        setCurrentPosition(position.toVector());
    }

    /**
     * Draws the chest's current animation on the given canvas.
     *
     * @param canvas the canvas on which to draw the chest's animation
     */
    public void draw(Canvas canvas) {
        animation.draw(canvas);
    }

    /**
     * Returns whether the chest occupies a cell space.
     *
     * @return true if the chest occupies the cell space
     */
    @Override
    public boolean takeCellSpace() {
        return true;
    }

    /**
     * Returns whether the chest is interactable within a cell.
     *
     * @return true if the chest can be interacted with in a cell, false otherwise
     */
    @Override
    public boolean isCellInteractable() {
        return !isOpen;
    }

    /**
     * Returns whether the chest is interactable in view.
     *
     * @return true if the chest can be interacted with in view, false otherwise
     */
    @Override
    public boolean isViewInteractable() {
        return !isOpen;
    }

    /**
     * Accepts interactions from visitors.
     *
     * @param v                     the visitor
     * @param isCellInteraction     true if the interaction is cell-based, false if not
     */
    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        if (v != null) {
            ((ICoopInteractionVisitor) v).interactWith(this, isCellInteraction);
        }
    }

    /**
     * Retrieves the list of items currently in the inventory.
     *
     * @return a list of ICoopCollectable items in the inventory
     */
    public List<ICoopCollectable> getItems() {
        return items;
    }
}