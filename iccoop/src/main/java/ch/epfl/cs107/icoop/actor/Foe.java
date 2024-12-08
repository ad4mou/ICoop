package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.play.areagame.actor.MovableAreaEntity;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.engine.actor.Actor;
import ch.epfl.cs107.play.engine.actor.Animation;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.Transform;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.window.Canvas;

import java.util.List;

import static ch.epfl.cs107.icoop.actor.ICoopPlayer.ANIMATION_DURATION;

public abstract class Foe extends MovableAreaEntity {
    private Health health;
    private final List<Damage> vulnerabilities;
    private boolean isImmune = false;
    private static final float IMMUNITY_DURATION = 100;
    private float immunityTimer = 0;
    private Animation deathAnimation;
    private boolean isDying = false;
    private boolean isDead = false;


    public Foe(Area owner, Orientation orientation, DiscreteCoordinates coordinates,int maxHealthPoints, List<Damage> vulnerabilities) {
        super(owner, orientation, coordinates);
        health = new Health(this, Transform.I.translated(0, 1.75f), maxHealthPoints,
                false);
        this.vulnerabilities = vulnerabilities;
        deathAnimation = new Animation("icoop/vanish", 7, 2, 2, this , 32, 32, new
                Vector(-0.5f, 0f), ANIMATION_DURATION/7, false);
    }

    public void takeDamage(Damage type, int damage) {
        if (isImmune || !vulnerabilities.contains(type)) return;
        else health.decrease(damage);
        /*
        } else {
            isImmune = true;
            immunityTimer = IMMUNITY_DURATION;
        }*/
    }

    public boolean isDead() { return isDead; }

    public void draw(Canvas canvas) {
        if (!isDying){
            //animation.draw(canvas)
        }
        else {
            deathAnimation.draw(canvas);
        }

    }


    @Override
    public void update(float deltaTime) {
        if (isImmune) {
            immunityTimer -= deltaTime;
            if (immunityTimer <= 0) {
                isImmune = false;
            }
        }
        if (health.isOff()) {
            isDying = true;
            if (deathAnimation.isCompleted()) isDead = true;
        }
        super.update(deltaTime);
    }

    public void leaveArea() {getOwnerArea().unregisterActor(this);}
}




