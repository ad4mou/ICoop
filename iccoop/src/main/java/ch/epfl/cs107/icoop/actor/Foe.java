package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.actor.Interactor;
import ch.epfl.cs107.play.areagame.actor.MovableAreaEntity;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.Actor;
import ch.epfl.cs107.play.engine.actor.Animation;
import ch.epfl.cs107.play.engine.actor.OrientedAnimation;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.Transform;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.math.random.RandomGenerator;
import ch.epfl.cs107.play.window.Canvas;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static ch.epfl.cs107.icoop.actor.ICoopPlayer.ANIMATION_DURATION;
import static ch.epfl.cs107.play.math.Orientation.*;
import static ch.epfl.cs107.play.math.Orientation.RIGHT;

public abstract class Foe extends MoveableICoopEntity{
    private final Health health;
    private final Damage[] vulnerabilities;
    private boolean isImmune = false;
    private static final int IMMUNITY_DURATION = 20;
    private int immunityTimer = 0;
    private OrientedAnimation animation;
    private Animation deathAnimation;
    public static final int ANIMATION_DURATION = 24;
    private DeathState deathState;
    private enum DeathState {Alive, Dying, Dead}
    private int speedFactor;



    /**
     * Creates a new Foe instance with the specified parameters.
     * Initializes health, vulnerabilities, death animation, and other properties of the Foe.
     *
     * @param owner             the area where the Foe is located
     * @param orientation       the initial orientation of the Foe
     * @param coordinates       the coordinates where the Foe will be placed
     * @param maxHealthPoints   the maximum health of the Foe
     * @param vulnerabilities   the types of damage the Foe is vulnerable to
     */
    public Foe(Area owner, Orientation orientation, DiscreteCoordinates coordinates,int maxHealthPoints, Damage... vulnerabilities) {
        super(owner, orientation, coordinates);
        health = new Health(this, Transform.I.translated(0, 2f), maxHealthPoints,
                false);
        this.vulnerabilities = vulnerabilities;
        deathAnimation = new Animation("icoop/vanish", 7, 2, 2, this , 32, 32, new
                Vector(-0.5f, 0f), ANIMATION_DURATION/7, false);
        deathState = DeathState.Alive;
        speedFactor = 1;
    }

    /**
     * The Foe takes damage of the specified type and amount.
     * If the Foe is immune, it does not take damage. Immunity is applied after each damage.
     *
     * @param type   the type of damage the Foe is taking
     * @param damage the amount of damage the Foe is taking
     */
    public void takeDamage(Damage type, int damage) {
        if (isImmune);
        else for (Damage d : vulnerabilities) {
            if (d.equals(type)) {
                health.decrease(damage);
                isImmune = true;
                immunityTimer = IMMUNITY_DURATION;
            }
        }
    }

    /**
     * Checks if the Foe is alive.
     *
     * @return {@code true} if the Foe is alive, {@code false} otherwise
     */
    public boolean isAlive() {return deathState == DeathState.Alive;}

    /**
     * Checks if the Foe is dead.
     *
     * @return {@code true} if the Foe is dead, {@code false} otherwise
     */
    public boolean isDead() { return deathState == DeathState.Dead; }

    /**
     * Sets the current animation for the Foe.
     *
     * @param animation the animation to be set
     */
    public void setAnimation(OrientedAnimation animation) { this.animation = animation;}

    /**
     * Gets the current animation of the Foe.
     *
     * @return the current animation of the Foe
     */
    protected OrientedAnimation getAnimation() { return animation; }

    /**
     * Sets the speed factor of the Foe, affecting its movement speed.
     *
     * @param speedFactor the speed factor to be set
     */
    protected void setSpeedFactor(int speedFactor) { this.speedFactor = speedFactor;}

    /**
     * Gets the current speed factor of the Foe.
     *
     * @return the speed factor of the Foe
     */
    protected int getSpeedFactor() { return speedFactor; }

    /**
     * Draws the Foe on the canvas, depending on its current state (alive, dying, dead).
     *
     * @param canvas the canvas where the Foe will be drawn
     */
    public void draw(Canvas canvas) {
        switch (deathState) {
            case Alive:
                if (isImmune) {
                    if (immunityTimer % 2 == 0) {
                        animation.draw(canvas);
                    }
                }
                else animation.draw(canvas);
                break;
            case Dying:
                deathAnimation.draw(canvas);
                break;
            default:
                    break;
        }
    }

    /**
     * Gets the current health of the Foe.
     *
     * @return the health of the Foe
     */
    protected Health getHealth() { return health; }

    /**
     * Makes the Foe shoot a flame projectile in its current orientation.
     */
    protected void shootFlame() {
        DiscreteCoordinates targetPosition = getCurrentMainCellCoordinates().jump(getOrientation().toVector());
        Fire fire = new Fire(getOwnerArea(), getOrientation(), targetPosition, 1, 30);
        if (getOwnerArea().canEnterAreaCells(fire, List.of(targetPosition))) {
            fire.enterArea(getOwnerArea(), targetPosition);

        }
    }

    /**
     * Makes the Foe move randomly within the area.
     * The Foe will change its orientation and move a short distance.
     */
    protected void randomMove(){
        double randDouble = RandomGenerator.getInstance().nextDouble() ;
        if (randDouble < 0.4){ //orientation change
            int randomInt = RandomGenerator.getInstance().nextInt(99);
            switch(randomInt/25) {
                case 0:
                    orientate(DOWN);
                    break;
                case 1:
                    orientate(UP);
                    break;
                case 2:
                    orientate(LEFT);
                    break;
                case 3:
                    orientate(RIGHT);
                    break;
                default:
                    break;
            }
        }
        move(ANIMATION_DURATION/speedFactor);
    }


    /**
     * Updates the Foe's state, including health, immunity, and death state.
     *
     * @param deltaTime the time since the last update
     */
    @Override
    public void update(float deltaTime) {
        switch (deathState) {
            case Alive:
                if (health.isOff()) {
                    deathState = DeathState.Dying;
                }
                else if (isImmune) {
                    immunityTimer -= deltaTime;
                    if (immunityTimer <= 0) {
                        isImmune = false;
                    }
                }
                animation.update(deltaTime);
                super.update(deltaTime);
                break;
            case Dying:
                deathAnimation.update(deltaTime);
                if (deathAnimation.isCompleted()) deathState = DeathState.Dead;
                break;
            case Dead:
                dropDiamond();
                leaveArea();
                break;
        }

    }

    /**
     * Determines whether the Foe wants cell interaction.
     *
     * @return {@code false} as the Foe does not want cell interaction
     */
    @Override
    public boolean wantsCellInteraction() { return false; }




    /**
     * Accepts interaction from an area visitor, delegating it to the appropriate handler.
     *
     * @param v                  the interaction visitor
     * @param isCellInteraction  {@code true} if the interaction is cell-based
     */
    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction){
        if (v==null);
        else ((ICoopInteractionVisitor) v).interactWith(this, isCellInteraction );
    }

    /**
     * Determines whether the Foe takes up space in the cell.
     *
     * @return {@code true} if the Foe is alive and occupies space, {@code false} otherwise
     */
    @Override
    public boolean takeCellSpace() { return deathState == DeathState.Alive; }


    /**
     * Handles the drop of a diamond when the Foe dies.
     * This method can be overridden by subclasses to specify the behavior of the diamond drop.
     */
    protected void dropDiamond(){}
}






