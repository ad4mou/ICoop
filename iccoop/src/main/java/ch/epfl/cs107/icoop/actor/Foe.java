package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.play.areagame.actor.Interactor;
import ch.epfl.cs107.play.areagame.actor.MovableAreaEntity;
import ch.epfl.cs107.play.areagame.area.Area;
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
    private static final int IMMUNITY_DURATION = 100;
    private int immunityTimer = 0;
    private OrientedAnimation animation;
    private Animation deathAnimation;
    private boolean isDying = false;
    private boolean isDead = false;
    private final int MAX_HEALTH;
    public static final int ANIMATION_DURATION = 24;



    public Foe(Area owner, Orientation orientation, DiscreteCoordinates coordinates,int maxHealthPoints, Damage... vulnerabilities) {
        super(owner, orientation, coordinates);
        health = new Health(this, Transform.I.translated(0, 1.75f), maxHealthPoints,
                false);
        MAX_HEALTH = maxHealthPoints;
        this.vulnerabilities = vulnerabilities;
        deathAnimation = new Animation("icoop/vanish", 7, 2, 2, this , 32, 32, new
                Vector(-0.5f, 0f), ANIMATION_DURATION/7, false);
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
        if (isDead()){
            leaveArea();
        }

    }

    public boolean isDead() { return isDead; }

    public void setAnimation(OrientedAnimation animation) { this.animation = animation;}

    protected OrientedAnimation getAnimation() { return animation; }

    public void draw(Canvas canvas) {
        if (!isDead()) {
            if (isImmune) {
                if (immunityTimer % 2 == 0) {
                    animation.draw(canvas);
                }
            } else {
                if (!isDying) {
                    animation.draw(canvas);
                } else {
                    deathAnimation.draw(canvas);
                    if (deathAnimation.isCompleted()) {
                        isDead=true;
                        leaveArea();
                    }
                }
            }
        }
    }

    protected Health getHealth() { return health; }

    @Override
    public void update(float deltaTime) {
        if (isDead) {
            leaveArea();
            return;
        }

        if (isImmune) {
            immunityTimer -= deltaTime;
            if (immunityTimer <= 0) {
                isImmune = false;
            }
        }

        if (isDying) {
            deathAnimation.update(deltaTime);
            if (deathAnimation.isCompleted()) {
                isDead = true;
            }
        } else if (!isImmune && health.isOff()) {
            isDying = true;
        }

        super.update(deltaTime);
    }
    public void leaveArea() {getOwnerArea().unregisterActor(this);}

    @Override
    public List<DiscreteCoordinates> getCurrentCells() {
        return List.of(getCurrentMainCellCoordinates());
    }

    @Override
    public boolean isCellInteractable() { return true;}

    @Override
    public boolean isViewInteractable() { return true;}

    @Override
    public boolean takeCellSpace() { return !isDying;}


}






