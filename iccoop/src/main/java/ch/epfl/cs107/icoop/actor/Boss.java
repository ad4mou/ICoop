package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.engine.actor.OrientedAnimation;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.math.random.RandomGenerator;
import ch.epfl.cs107.play.window.Canvas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static ch.epfl.cs107.play.math.Orientation.*;
import static ch.epfl.cs107.play.math.Orientation.LEFT;
import static java.lang.Math.abs;

/*
 *	Author:      Adam
 */
public class Boss extends Foe{
    private OrientedAnimation currentAnimation;
    private OrientedAnimation[] animations = new OrientedAnimation[2];
    private static final int MAX_INACTION = 24;
    private boolean inactive= false;
    private int inactionTimer;
    private boolean isAttacking;
    private BossInteractionHandler handler = new BossInteractionHandler();
    //private ICoopPlayer target;
    public static final int ANIMATION_DURATION = 24;
    private int bombFoeCooldown;
    private int fireCooldown;
    private boolean canLaunch;
    private boolean canFire;
    private int cooldown;
    private State state;

    private enum State{ Idle, Attacking, Inactive;}


    public Boss (Area owner, DiscreteCoordinates coordinates){
        super(owner, DOWN, coordinates, 15, Damage.PHYSICAL, Damage.WATER);
        final Orientation[] orders = {UP , LEFT , DOWN, RIGHT};
        final Vector anchor = new Vector(-0.5f, 0);
        animations[0] = new OrientedAnimation("icoop/darkLord", ANIMATION_DURATION / 3, this, anchor,
                orders, 3, 2, 2, 32, 32, true);
        animations[1] = new OrientedAnimation("icoop/darkLord.spell", ANIMATION_DURATION / 3, this, anchor,
                orders, 3, 2, 2, 32, 32, true);
        currentAnimation = animations[0];
        setAnimation(currentAnimation);

        setSpeedFactor(3);
        state = State.Idle;
        canLaunch = true;
        canFire = true;
    }

    public void update(float deltaTime){
        if (!canFire){}

        /*switch (state){
            case Inactive :
                break;
                case Idle:
                    break;
                    case Attacking:
                        break;
        }*/

        setAnimation(currentAnimation);
        if (inactive) {
            inactionTimer--;
            if (inactionTimer <= 0) {
                inactive = false;
            }
        }
        else {
            if (!isAttacking){
                if (!isDisplacementOccurs()) {
                    randomMove();
                    inactive = true;
                    inactionTimer = RandomGenerator.getInstance().nextInt(MAX_INACTION);
                }
            }

            else {
                if (canLaunch){
                    launchBombFoe();
                    cooldown = 200;
                    canLaunch = false;
                }
                else {
                    cooldown--;
                    if (cooldown <= 0){
                        canLaunch = true;
                    }
                }
                isAttacking = false;
                //targetedMove();
            }
        }
        super.update(deltaTime);
    }

    public void interactWith(Interactable other, boolean isCellInteraction){
        other.acceptInteraction(handler, isCellInteraction);
    }

    private class BossInteractionHandler implements ICoopInteractionVisitor {
        @Override
        public void interactWith(ICoopPlayer other, boolean isCellInteraction) {
            isAttacking = true;

        }
    }

    private void launchBombFoe(){
        DiscreteCoordinates targetPosition = getCurrentMainCellCoordinates().jump(getOrientation().toVector());
        BombFoe bombfoe = new BombFoe(getOwnerArea(), targetPosition);
        if (getOwnerArea().canEnterAreaCells(bombfoe, List.of(targetPosition))) {
            bombfoe.enterArea(getOwnerArea(), targetPosition);
        }
    }


    @Override
    public void draw(Canvas canvas) {
        getHealth().draw(canvas);
        super.draw(canvas);

    }

    public void shootFlame(Orientation orientation){
        if (canFire) {
            orientate(orientation);
            super.shootFlame();
            canFire = false;
        }
    }

    @Override
    public List<DiscreteCoordinates> getFieldOfViewCells() {
        if (isAttacking){
            return Collections.singletonList (getCurrentMainCellCoordinates().jump(getOrientation().toVector()));
        }
        else {
            List<DiscreteCoordinates> FOV = new ArrayList<>();
            DiscreteCoordinates currentCell = getCurrentMainCellCoordinates();
            FOV.add(currentCell);
            for (int i=1; i<=8; i++){
                switch (getOrientation()) {
                    case UP:
                        FOV.add(new DiscreteCoordinates(currentCell.x,currentCell.y+i));
                        break;
                    case DOWN:
                        FOV.add(new DiscreteCoordinates(currentCell.x,currentCell.y-i));
                        break;
                    case LEFT:
                        FOV.add(new DiscreteCoordinates(currentCell.x-i,currentCell.y));
                        break;
                    case RIGHT:
                        FOV.add(new DiscreteCoordinates(currentCell.x+i,currentCell.y));
                        break;
                    default :
                        break;
                }
            }
            return FOV;
        }
    }
}
