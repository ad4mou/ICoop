package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.actor.MovableAreaEntity;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.OrientedAnimation;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.math.random.RandomGenerator;
import ch.epfl.cs107.play.window.Canvas;

import java.util.List;

/**
 * Represents the HellSkull enemy in the game.
 * The HellSkull periodically shoots flames and interacts with other entities.
 */
public class HellSkull extends Foe {

    private static final float MIN_FLAME_INTERVAL = 0.5f;
    private static final float MAX_FLAME_INTERVAL = 2.0f;
    private static final int ANIMATION_DURATION = 12;

    private final HellSkullInteractionHandler handler = new HellSkullInteractionHandler();
    private float flameTimer;

    /**
     * Constructs a HellSkull instance with a specific area, orientation, and position.
     * The HellSkull is initialized with the given vulnerabilities and starts with a random flame timer.
     *
     * @param owner The area where the HellSkull is located.
     * @param orientation The initial orientation of the HellSkull.
     * @param coordinates The coordinates where the HellSkull is placed.
     */
    public HellSkull(Area owner, Orientation orientation, DiscreteCoordinates coordinates) {
        super(owner, orientation, coordinates, 1, Damage.PHYSICAL, Damage.WATER);
        regenerateFlameTimer();
        Orientation[] orders = new Orientation[]{Orientation.UP, Orientation.LEFT, Orientation.DOWN, Orientation.RIGHT};
        setAnimation(new OrientedAnimation("icoop/flameskull", ANIMATION_DURATION / 3, this,
                new Vector(-0.5f, -0.5f), orders, 3, 2, 2, 32, 32, true));
    }

    /**
     * Regenerates a random flame timer interval between a minimum and maximum value.
     */
    private void regenerateFlameTimer() {
        flameTimer = RandomGenerator.getInstance().nextFloat(MIN_FLAME_INTERVAL, MAX_FLAME_INTERVAL);
    }

    /**
     * Updates the HellSkull's behavior. The HellSkull will shoot a flame when the timer reaches 0
     * and regenerate the flame timer.
     *
     * @param deltaTime The time elapsed since the last update.
     */
    @Override
    public void update(float deltaTime) {
        flameTimer -= deltaTime;
        if (flameTimer <= 0) {
            shootFlame();
            regenerateFlameTimer();
        }
        super.update(deltaTime);
    }

    /**
     * Returns the field of view cells for the HellSkull. This is a list containing the HellSkull's current position.
     *
     * @return A list of DiscreteCoordinates representing the HellSkull's field of view.
     */
    @Override
    public List<DiscreteCoordinates> getFieldOfViewCells() {
        return List.of(getCurrentMainCellCoordinates());
    }

    /**
     * Determines whether the HellSkull can take up space in the current cell.
     * In this case, the HellSkull cannot occupy space in a cell.
     *
     * @return False, since the HellSkull doesn't take up space in a cell.
     */
    @Override
    public boolean takeCellSpace() {
        return false;
    }

    /**
     * Determines whether the HellSkull wants to interact with view-based entities.
     *
     * @return False, since the HellSkull does not interact with view-based entities.
     */
    @Override
    public boolean wantsViewInteraction() {
        return false;
    }

    /**
     * Determines whether the HellSkull wants to interact with cell-based entities.
     *
     * @return True, since the HellSkull can interact with entities in its cell.
     */
    @Override
    public boolean wantsCellInteraction() {
        return true;
    }

    /**
     * Handles interaction with other entities. The HellSkull can interact with players or other foes.
     *
     * @param other The entity interacting with the HellSkull.
     * @param isCellInteraction Whether the interaction is cell-based.
     */
    public void interactWith(Interactable other, boolean isCellInteraction) {
        other.acceptInteraction(handler, isCellInteraction);
    }

    /**
     * The interaction handler for the HellSkull. Defines how the HellSkull interacts with players and other foes.
     */
    private class HellSkullInteractionHandler implements ICoopInteractionVisitor {

        /**
         * Interacts with a player when the HellSkull is in the same cell as the player.
         * If it's a cell interaction, the player takes fire damage.
         *
         * @param other The player interacting with the HellSkull.
         * @param isCellInteraction Whether the interaction is cell-based.
         */
        @Override
        public void interactWith(ICoopPlayer other, boolean isCellInteraction) {
            if (isAlive()) {
                DiscreteCoordinates a = getCurrentMainCellCoordinates();
                DiscreteCoordinates b = other.getCurrentMainCellCoordinates();
                if (a.x == b.x && a.y == b.y) {
                    if (isCellInteraction) {
                        other.takeAHit(Damage.FIRE, 1);
                    }
                }
            }
        }

        /**
         * Interacts with another foe when they are in the same cell.
         * If it's a cell interaction, the foe takes fire damage.
         *
         * @param other The other foe interacting with the HellSkull.
         * @param isCellInteraction Whether the interaction is cell-based.
         */
        @Override
        public void interactWith(Foe other, boolean isCellInteraction) {
            DiscreteCoordinates a = getCurrentMainCellCoordinates();
            DiscreteCoordinates b = other.getCurrentMainCellCoordinates();
            if (a.x == b.x && a.y == b.y) {
                if (isCellInteraction) {
                    other.takeDamage(Damage.FIRE, 1);
                }
            }
        }
    }

    /**
     * Enters a specified area at the given position, registering the HellSkull in the area and setting its position.
     *
     * @param area The area where the HellSkull enters.
     * @param position The position where the HellSkull should be placed.
     */
    public void enterArea(Area area, DiscreteCoordinates position) {
        area.registerActor(this);
        setOwnerArea(area);
        setCurrentPosition(position.toVector());
    }
}