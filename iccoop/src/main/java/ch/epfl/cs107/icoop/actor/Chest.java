package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.Animation;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.window.Canvas;

import java.util.ArrayList;
import java.util.List;

public class Chest extends ICoopCollectable implements Interactable {

    private boolean isOpen = false;
    private Animation closedAnimation;
    private Animation openAnimation;
    private final int ANIMATION_DURATION = 24;
    private ArrayList<ICoopCollectable> items = new ArrayList<>();
    /**
     * Constructs a new Chest object.
     *
     * @param area  the area where the chest is placed
     * @param coords the initial coordinates of the chest
     */
    public Chest(Area area, DiscreteCoordinates coords,List<ICoopCollectable> items) {
        super(area, Orientation.DOWN, coords);
        this.items = new ArrayList<>(items);
        closedAnimation = new Animation("icoop/Chest1", 2, 1, 1, this, 16, 16, ANIMATION_DURATION / 2, true);
        openAnimation = new Animation("icoop/Chest2", 2, 1, 1, this, 16, 16, ANIMATION_DURATION / 2, true);
    }

    /**
     * Updates the chest's state, including the animation based on its open/closed status.
     *
     * @param deltaTime the time in seconds since the last update
     */
    @Override
    public void update(float deltaTime) {
        super.update(deltaTime);
    }

    /**
     * Opens the chest, changing its animation to the open state.
     */
    public void open() {
        isOpen = true;
    }

    /**
     * Closes the chest, changing its animation back to the closed state.
     */
    public void close() {
        isOpen = false;
    }

    /**
     * Draws the chest's current animation on the given canvas.
     *
     * @param canvas the canvas on which to draw the chest's animation
     */
    public void draw(Canvas canvas) {
        if (!isOpen) {
            closedAnimation.draw(canvas);
        } else {
            openAnimation.draw(canvas);
        }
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

    public List<ICoopCollectable> getItems() {
        return items;
    }

    public void removeItem(ICoopCollectable item) {
        items.remove(item);
    }
}