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
import ch.epfl.cs107.play.window.Canvas;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static ch.epfl.cs107.icoop.actor.ICoopPlayer.ANIMATION_DURATION;

public abstract class Foe extends MovableAreaEntity implements Interactor {
    private final Health health;
    private final Damage[] vulnerabilities;
    private boolean isImmune = false;
    private static final int IMMUNITY_DURATION = 20;
    private int immunityTimer = 0;
    private OrientedAnimation animation;
    private Animation deathAnimation;
    private final int MAX_HEALTH;
    public static final int ANIMATION_DURATION = 24;
    private DeathState deathState;
    private enum DeathState {Alive, Dying, Dead}
    private boolean hasLeftArea = false;



    public Foe(Area owner, Orientation orientation, DiscreteCoordinates coordinates,int maxHealthPoints, Damage... vulnerabilities) {
        super(owner, orientation, coordinates);
        health = new Health(this, Transform.I.translated(0, 1.75f), maxHealthPoints,
                false);
        MAX_HEALTH = maxHealthPoints;
        this.vulnerabilities = vulnerabilities;
        deathAnimation = new Animation("icoop/vanish", 7, 2, 2, this , 32, 32, new
                Vector(-0.5f, 0f), ANIMATION_DURATION/7, false);
        deathState = DeathState.Alive;
    }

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

    public boolean isAlive() {return deathState == DeathState.Alive;}

    public boolean isDead() { return deathState == DeathState.Dead; }

    public void setAnimation(OrientedAnimation animation) { this.animation = animation;}

    protected OrientedAnimation getAnimation() { return animation; }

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

    protected Health getHealth() { return health; }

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
                } else animation.update(deltaTime);
                super.update(deltaTime);
                break;
            case Dying:
                deathAnimation.update(deltaTime);
                if (deathAnimation.isCompleted()) deathState = DeathState.Dead;
                break;
            case Dead:
                leaveArea();
                break;
        }

    }
    public void leaveArea() {
        if (!hasLeftArea) {
            if (getOwnerArea() != null) {
                getOwnerArea().unregisterActor(this); // Unregister the actor
                setOwnerArea(null); // Clear the reference to the owner area
            }
            hasLeftArea = true;
        }
    }

    @Override
    public List<DiscreteCoordinates> getCurrentCells() {
        return List.of(getCurrentMainCellCoordinates());
    }

    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction){
        if (v==null);
        else ((ICoopInteractionVisitor) v).interactWith (this, isCellInteraction );
    }

    @Override
    public boolean isCellInteractable() { return true;}

    @Override
    public boolean isViewInteractable() { return true;}

    @Override
    public boolean takeCellSpace() { return deathState == DeathState.Alive; }


}






