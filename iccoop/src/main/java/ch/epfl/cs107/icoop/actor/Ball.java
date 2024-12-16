package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.engine.actor.Animation;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.window.Canvas;

import java.util.List;

public class Ball extends Projectile implements ElementalEntity{
    private static final int WATER_DAMAGE = 1;
    private static final int FIRE_DAMAGE = 1;
    private Animation animation;
    private BallInteractionHandler handler = new BallInteractionHandler();
    private boolean element;
    private String name;
    private final static int ANIMATION_DURATION = 12;

    /**
     * Constructs a new Ball object.
     *
     * @param area        the area where the ball is placed
     * @param orientation the orientation of the ball
     * @param coords      the initial coordinates of the ball
     * @param speed       the speed of the ball's movement
     * @param element     the element type of the ball (true for water, false for fire)
     */
    public Ball(Area area, Orientation orientation, DiscreteCoordinates coords, int speed, boolean element) {
        super(area, orientation,coords, speed, 100);
        this.element = element;
        if (element) {
            name = "icoop/magicWaterProjectile";
            }
        else {
            name = "icoop/magicFireProjectile"; }
        animation = new Animation(name, 4, 1, 1, this , 32, 32,
                ANIMATION_DURATION/4, true);
    }

    /**
     * Gets the element type of the ball.
     *
     * @return true if the ball is water element, false if it's fire element
     */
    public boolean element(){ return element; }

    /**
     * Updates the ball's animation and movement based on elapsed time.
     *
     * @param deltaTime the time in seconds since the last update
     */
    public void update(float deltaTime){
        animation.update(deltaTime);
        super.update(deltaTime);
    }



    /**
     * Handles interactions with other interactable objects in the game.
     *
     * @param other               the object to interact with
     * @param isCellInteraction   true if the interaction is cell-based, false if not
     */
    public void interactWith(Interactable other, boolean isCellInteraction){
        other.acceptInteraction(handler, isCellInteraction);
    }




    /**
     * Defines the behavior for interactions when the ball collides with various objects.
     */
    private class BallInteractionHandler implements ICoopInteractionVisitor {
        /**
         * Handles interaction with a Foe object.
         * Deals damage based on the ball's element (fire or water) to the foe.
         *
         * @param other             the foe object being interacted with
         * @param isCellInteraction true if the interaction is cell-based, false if not
         */
        @Override
        public void interactWith(Foe other, boolean isCellInteraction){
            if (other.isAlive()){
                if (element) {
                    other.takeDamage(Damage.WATER, WATER_DAMAGE);
                }else other.takeDamage(Damage.FIRE, FIRE_DAMAGE);
                leaveArea();
            }

        }

        /**
         * Handles interaction with a Bomb object.
         * Causes the bomb to explode when the ball interacts with it.
         *
         * @param other             the bomb object being interacted with
         * @param isCellInteraction true if the interaction is cell-based, false if not
         */
        @Override
        public void interactWith(Bomb other, boolean isCellInteraction){
            other.explode();
            leaveArea();
        }

        /**
         * Handles interaction with a Rock object.
         * Destroys the rock when the ball interacts with it.
         *
         * @param other             the rock object being interacted with
         * @param isCellInteraction true if the interaction is cell-based, false if not
         */
        @Override
        public void interactWith(Rock other, boolean isCellInteraction) {
            other.destroy();
            leaveArea();
        }
    }


    /**
     * Gets the cells that represent the ball's field of view.
     *
     * @return a list of discrete coordinates representing the cells in the ball's field of view
     */
    public List<DiscreteCoordinates> getFieldOfViewCells() {
        return List.of(getCurrentMainCellCoordinates());
    }

    /**
     * Draws the ball's animation on the canvas.
     *
     * @param canvas the canvas on which to draw the ball's animation
     */
    @Override
    public void draw(Canvas canvas) {
        animation.draw(canvas);
    }









}
