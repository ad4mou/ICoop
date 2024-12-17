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

    protected void setSpeedFactor(int speedFactor) { this.speedFactor = speedFactor;}

    protected int getSpeedFactor() { return speedFactor; }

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

    @Override
    public boolean wantsCellInteraction() { return false; }




    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction){
        if (v==null);
        else ((ICoopInteractionVisitor) v).interactWith(this, isCellInteraction );
    }

    @Override
    public boolean takeCellSpace() { return deathState == DeathState.Alive; }


    protected void dropDiamond(){}
}






