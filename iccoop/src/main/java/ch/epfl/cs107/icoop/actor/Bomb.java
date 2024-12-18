package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.icoop.handler.ICoopInventory;
import ch.epfl.cs107.icoop.handler.ICoopItem;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.actor.Interactor;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.Animation;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.window.Canvas;

import java.util.ArrayList;
import java.util.List;

//can still be cleaned up a lot.

public class Bomb extends ICoopCollectable implements Interactor {

    private int timer;
    private boolean isActivated = false;
    boolean isExploding = false;
    private boolean hasExploded = false;
    private Animation animation;
    private final int ANIMATION_DURATION = 24;
    private final BombInteractionHandler handler = new BombInteractionHandler();
    private boolean immunity = true;
    private int immunityTimer = 8;


    /**
     * Constructs a new Bomb object.
     *
     * @param area  the area where the bomb is placed
     * @param coords the initial coordinates of the bomb
     */
    public Bomb(Area area, DiscreteCoordinates coords) {
        super(area, coords);
        timer = 50;
        animation =  new Animation("icoop/explosive", 2, 1, 1, this , 16, 16,
                ANIMATION_DURATION/2, true);
    }
    /**
     * Constructor for chest items(that do not need coordinates of their own
     * @param area of belonging
     */
    public Bomb(Area area){
        this(area, new DiscreteCoordinates(0,0));
    }
    /**
     * Gets the immunity status of the bomb.
     *
     * @return true if the bomb is immune, false otherwise
     */
    public boolean immunity() { return immunity; }



    /**
     * Updates the bomb's state, including the timer, animation, and explosion logic.
     *
     * @param deltaTime the time in seconds since the last update
     */
    @Override
    public void update(float deltaTime) {
        if (immunity){
            immunityTimer--;
            if (immunityTimer <= 0){
                immunity = false;
            }
        }

        if (isActivated) {
            animation.update(deltaTime);
            if (!isExploding) {
                timer--;
                if (timer <= 0) {
                    explode();
                }
            }
            else {
                if (animation.isCompleted()){
                    hasExploded = true;
                }
            }
        }
        if (hasExploded) leaveArea();
        super.update(deltaTime);
    }

    @Override
    public void collect(ICoopPlayer player, ICoopInventory inventory, boolean element){
        if (inventory.addPocketItem(ICoopItem.EXPLOSIVE,1)) super.collect();
    }


    /**
     * Activates the bomb, starting the countdown for the explosion.
     */
    public void activate() {isActivated = true;}


    /**
     * Triggers the explosion state for the bomb and changes its animation.
     */
    public void explode() {
        isActivated = true;
        isExploding = true;
        animation = new Animation("icoop/explosion", 7, 2, 2, this, 32,
                32, new Vector(-0.5f, -0.5f), ANIMATION_DURATION/7, false);
    }


    /**
     * Draws the bomb's current animation on the given canvas.
     *
     * @param canvas the canvas on which to draw the bomb's animation
     */
    public void draw(Canvas canvas) {animation.draw(canvas);}


    /**
     * Gets the cells that represent the bomb's field of view.
     * The bomb considers the 4 neighboring cells and its own position.
     *
     * @return a list of discrete coordinates representing the bomb's field of view
     */
    @Override
    public List<DiscreteCoordinates> getFieldOfViewCells() {
        List<DiscreteCoordinates> fieldOfView = new ArrayList<>();
        DiscreteCoordinates position = getCurrentMainCellCoordinates();
        fieldOfView.add(position);
        // adds the 4 closest Cells
        fieldOfView.add(new DiscreteCoordinates(position.x + 1, position.y)); // Right
        fieldOfView.add(new DiscreteCoordinates(position.x - 1, position.y)); // Left
        fieldOfView.add(new DiscreteCoordinates(position.x, position.y + 1)); // Up
        fieldOfView.add(new DiscreteCoordinates(position.x, position.y - 1)); // Down

        return fieldOfView;
    }

    /**
     * Handles interactions with other interactable objects.
     *
     * @param other               the object to interact with
     * @param isCellInteraction   true if the interaction is cell-based, false if not
     */
    @Override
    public void interactWith(Interactable other, boolean isCellInteraction) {
        other.acceptInteraction(handler, isCellInteraction);
    }
    /**
     * Defines the behavior for interactions when the bomb collides with various objects.
     */
    private class BombInteractionHandler implements ICoopInteractionVisitor {

        /**
         * Handles interaction with a Rock object.
         * Destroys the rock if it's within the bomb's field of view.
         *
         * @param other             the rock object being interacted with
         * @param isCellInteraction true if the interaction is cell-based, false if not
         */
        @Override
        public void interactWith(Rock other, boolean isCellInteraction){
            DiscreteCoordinates rock = other.getCurrentMainCellCoordinates();
            for (DiscreteCoordinates a : getFieldOfViewCells()){
                if (a.equals(rock)){
                    other.destroy();
                }
            }
        }

        /**
         * Handles interaction with an ICoopPlayer object.
         * Deals damage to the player if they're within the bomb's field of view and the bomb is not a cell interaction.
         *
         * @param other             the player object being interacted with
         * @param isCellInteraction true if the interaction is cell-based, false if not
         */
        @Override
        public void interactWith(ICoopPlayer other, boolean isCellInteraction){
            DiscreteCoordinates player = other.getCurrentMainCellCoordinates();
            for (DiscreteCoordinates a : getFieldOfViewCells()){
                if (a.x == player.x && a.y == player.y){
                    if (!isCellInteraction){
                        other.takeAHit( Damage.PHYSICAL,2);
                    }
                }
            }
        }

        /**
         * Handles interaction with another Bomb object.
         * Activates the other bomb if it is within the current bomb's field of view.
         *
         * @param other             the other bomb object being interacted with
         * @param isCellInteraction true if the interaction is cell-based, false if not
         */
        @Override
        public void interactWith(Bomb other, boolean isCellInteraction) {
            DiscreteCoordinates bomb = other.getCurrentMainCellCoordinates();
            for (DiscreteCoordinates a : getFieldOfViewCells()) {
                if (a.x == bomb.x && a.y == bomb.y) {
                    other.activate();
                }
            }
        }

        /**
         * Handles interaction with an ElementalWall object.
         * Destroys the wall if it's within the bomb's field of view.
         *
         * @param other             the wall object being interacted with
         * @param isCellInteraction true if the interaction is cell-based, false if not
         */
        @Override
        public void interactWith(ElementalWall other, boolean isCellInteraction ) {
            DiscreteCoordinates wall = other.getCurrentMainCellCoordinates();
            for (DiscreteCoordinates a : getFieldOfViewCells()){
                if (a.x == wall.x && a.y == wall.y){
                    other.destroy();
                }
            }
        }

        @Override
        public void interactWith(Foe other, boolean isCellInteraction){
            if (other instanceof Boss) other.takeDamage(Damage.PHYSICAL, 4);
        }

    }

    /**
     * Returns whether the bomb wants cell interaction.
     *
     * @return true if the bomb is exploding, false otherwise
     */
    @Override
    public boolean wantsCellInteraction() {
        return isExploding;
    }

    /**
     * Returns whether the bomb wants view interaction.
     *
     * @return true if the bomb is exploding, false otherwise
     */
    @Override
    public boolean wantsViewInteraction() {return isExploding;}



    /**
     * Indicates whether the bomb occupies a cell space.
     *
     * @return true if the bomb is activated and occupies the cell space, false otherwise
     */
    @Override
    public boolean takeCellSpace() {return isActivated;}

    /**
     * Indicates whether the bomb is interactable within a cell.
     *
     * @return true if the bomb can be interacted with in a cell, false otherwise
     */
    @Override
    public boolean isCellInteractable() {
        return timer!=0 && !isActivated && !isCollected();
    }

    /**
     * Indicates whether the bomb is interactable in view.
     *
     * @return true if the bomb can be interacted with in view, false otherwise
     */
    @Override
    public boolean isViewInteractable() {
        return timer!=0;
    }

    //Still not sure how this method should be. To Confirm.
    /**
     * Accepts interactions from visitors.
     *
     * @param v                     the visitor
     * @param isCellInteraction     true if the interaction is cell-based, false if not
     */
    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        if (v==null);
        else {

            if ((!hasExploded) /*&& ( visitor.wantsViewInteraction())*/){
                ((ICoopInteractionVisitor) v).interactWith (this, isCellInteraction );
            }
            /*\else if ((!hasExploded)&&(!isActivated)&&(visitor.wantsCellInteraction())) {
                ((ICoopInteractionVisitor) v).interactWith (this, isCellInteraction );
            }*/
        }

    }

}
