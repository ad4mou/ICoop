package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.play.areagame.actor.MovableAreaEntity;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.engine.actor.Actor;
import ch.epfl.cs107.play.engine.actor.Animation;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.Vector;

import java.util.List;

import static ch.epfl.cs107.icoop.actor.ICoopPlayer.ANIMATION_DURATION;

public abstract class Foe extends MovableAreaEntity {
    private int healthPoints;
    private final int maxHealthPoints;
    private final List<Damage> vulnerabilities;
    private boolean isImmune = false;
    private static final float IMMUNITY_DURATION = 100;
    private float immunityTimer = 0;

    public Foe(Area owner, Orientation orientation, DiscreteCoordinates coordinates,int maxHealthPoints, List<Damage> vulnerabilities) {
        super(owner, orientation, coordinates);
        this.maxHealthPoints = maxHealthPoints;
        this.healthPoints = maxHealthPoints;
        this.vulnerabilities = vulnerabilities;
    }

    public void takeDamage(Damage type, int damage) {
        if (isImmune || !vulnerabilities.contains(type)) return;
        else healthPoints -= damage;
        if (healthPoints <= 0) {
            die();
        } else {
            isImmune = true;
            immunityTimer = IMMUNITY_DURATION;
        }
    }

    private void die() {
        playDeathAnimation();
        leaveArea();
    }

    @Override
    public void update(float deltaTime) {
        if (isImmune) {
            immunityTimer -= deltaTime;
            if (immunityTimer <= 0) {
                isImmune = false;
            }
        }
        super.update(deltaTime);
    }

    protected void playDeathAnimation(){
        new Animation("icoop/vanish", 7, 2, 2, this , 32, 32, new
                Vector(-0.5f, 0f), ANIMATION_DURATION/7, false);
    }
    public void leaveArea() {getOwnerArea().unregisterActor(this);}
}




