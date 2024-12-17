package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.engine.actor.Animation;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.window.Canvas;

import java.util.List;

public class Fire extends Projectile{
    private static final int FIRE_DAMAGE = 1;
    private final Animation animation;
    private FireInteractionHandler handler = new FireInteractionHandler();

    /**
     * Creates a new Fire projectile with the specified area, orientation, coordinates, speed, and maximum distance.
     * The Fire projectile is visually represented using an animation.
     *
     * @param area         the area where the fire is located
     * @param orientation  the orientation of the fire projectile
     * @param coords       the coordinates where the fire starts
     * @param speed        the speed at which the fire projectile moves
     * @param maxDistance  the maximum distance the fire can travel
     */
    public Fire(Area area, Orientation orientation, DiscreteCoordinates coords, int speed, int maxDistance) {
        super(area, orientation,coords, speed, maxDistance);
        animation = new Animation("icoop/fire", 7, 1, 1, this , 16, 16,
                        4, true);
    }

    /**
     * Updates the fire projectile's animation and its movement.
     *
     * @param deltaTime the time elapsed since the last update
     */
    public void update(float deltaTime){
        animation.update(deltaTime);
        super.update(deltaTime);
    }



    /**
     * Handles interactions between the Fire projectile and other interactable entities.
     * It delegates the interaction logic to the {@code FireInteractionHandler}.
     *
     * @param other             the entity interacting with the fire projectile
     * @param isCellInteraction true if the interaction is cell-based, false otherwise
     */
    public void interactWith(Interactable other, boolean isCellInteraction){
        other.acceptInteraction(handler, isCellInteraction);
    }




    /**
     * A handler class that defines how the Fire projectile interacts with different entities,
     * such as foes, players, and bombs.
     */
    private class FireInteractionHandler implements ICoopInteractionVisitor {

        /**
         * Handles interactions between the Fire projectile and a foe. The foe takes fire damage.
         *
         * @param other             the foe interacting with the fire
         * @param isCellInteraction {@code true} if the interaction is cell-based, {@code false} otherwise
         */
        @Override
        public void interactWith(Foe other, boolean isCellInteraction){
            other.takeDamage(Damage.FIRE, FIRE_DAMAGE);
        }
        /**
         * Handles interactions between the Fire projectile and a player. The player takes fire damage.
         *
         * @param other             the player interacting with the fire
         * @param isCellInteraction {@code true} if the interaction is cell-based, {@code false} otherwise
         */
        @Override
        public void interactWith(ICoopPlayer other, boolean isCellInteraction){
            other.takeAHit( Damage.FIRE,FIRE_DAMAGE);
        }
        /**
         * Handles interactions between the Fire projectile and a bomb. The bomb is activated.
         *
         * @param other             the bomb interacting with the fire
         * @param isCellInteraction {@code true} if the interaction is cell-based, {@code false} otherwise
         */
        @Override
        public void interactWith(Bomb other, boolean isCellInteraction){
            other.activate();
        }
    }




    /**
     * Draws the Fire projectile's animation on the canvas.
     *
     * @param canvas the canvas on which the Fire projectile is drawn
     */
    @Override
    public void draw(Canvas canvas) {
        animation.draw(canvas);
    }









}
