package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.DialogHandler;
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

/*
 *	Author:      Adam
 */
public class Boss extends Foe{
    private OrientedAnimation currentAnimation;
    private OrientedAnimation[] animations = new OrientedAnimation[2];
    private static final int MAX_INACTION = 24;
    private BossInteractionHandler handler = new BossInteractionHandler();
    public static final int ANIMATION_DURATION = 8;
    private static final int SPELL_ANIMATION_DURATION = 2;
    private int bombFoeCooldown;
    private int fireCooldown;
    private int inactionCooldown;
    private boolean canLaunch;
    private boolean canFire;
    private State state;
    private DialogHandler ICoop;
    private int regenCount;
    private Diamond diamond;

    /**
     * Defines the states of the Boss entity.
     */
    private enum State{
        Idle, Attacking, Inactive, Firing;
    }


    /**
     * Constructs a Boss with specified owner area, position, and dialog handler.
     *
     * @param owner       the area where the Boss is located
     * @param coordinates the initial coordinates of the Boss
     * @param ICoop       the dialog handler for interactions
     */
    public Boss (Area owner, DiscreteCoordinates coordinates, DialogHandler ICoop){
        super(owner, DOWN, coordinates, 30, Damage.PHYSICAL, Damage.WATER);
        final Orientation[] orders = {UP , LEFT , DOWN, RIGHT};
        final Vector anchor = new Vector(-0.5f, 0);
        animations[0] = new OrientedAnimation("icoop/darkLord", ANIMATION_DURATION, this, anchor,
                orders, 3, 2, 2, 32, 32, true);
        animations[1] = new OrientedAnimation("icoop/darkLord.spell", SPELL_ANIMATION_DURATION, this, anchor,
                orders, 3, 2, 2, 32, 32, false);
        currentAnimation = animations[0];
        setAnimation(currentAnimation);

        setSpeedFactor(3);
        state = State.Idle;
        canLaunch = true;
        canFire = true;
        this.ICoop = ICoop;
        regenCount = 3;
    }



    /**
     * Updates the state and behavior of the Boss.
     *
     * @param deltaTime the time elapsed since the last update
     */
    public void update(float deltaTime){
        //the Boss has the ability to make a big attack when his life is at half, he can do it 3 times.
        if (getHealth().isHalf() && regenCount > 0) {
            currentAnimation = animations[1];
            if (currentAnimation.isCompleted()) {
                bigLaunch();
                currentAnimation.reset();
                currentAnimation = animations[0];
                getHealth().increase(5);
                regenCount--;
            }
        }


        if (!canFire) {
            fireCooldown--;
            if (fireCooldown<=0) canFire = true;
        }

        switch (state) {
            case Inactive:
                currentAnimation.reset();
                inactionCooldown--;
                if (inactionCooldown <= 0) {
                    state = State.Idle;
                }
                break;


            case Idle:
                if (!isDisplacementOccurs()) {
                    randomMove();
                    inactionCooldown = RandomGenerator.getInstance().nextInt(MAX_INACTION);
                    state = State.Inactive;
                }
                break;
            case Attacking:
                if (canLaunch){
                    currentAnimation = animations[1];
                    if (currentAnimation.isCompleted()) {
                        launchBombFoe();
                        canLaunch = false;
                        bombFoeCooldown = 200;
                        currentAnimation.reset();
                        currentAnimation = animations[0];
                        state = State.Idle;

                    }
                }
                else {
                    bombFoeCooldown--;
                    if (bombFoeCooldown<=0){
                        canLaunch = true;
                    }
                }
                break;

            case Firing:
                    currentAnimation = animations[1];
                    if (currentAnimation.isCompleted()) {
                        super.shootFlame();
                        fireCooldown = 10;
                        canFire = false;
                        currentAnimation.reset();
                        currentAnimation = animations[0];
                        state = State.Idle;

                    }
                    break;
        }
        setAnimation(currentAnimation);
        super.update(deltaTime);
    }

    /**
     * Defines the Boss's interaction behavior with other interactable entities.
     *
     * @param other            the entity to interact with
     * @param isCellInteraction whether the interaction is cell-based
     */
    public void interactWith(Interactable other, boolean isCellInteraction){
        other.acceptInteraction(handler, isCellInteraction);
    }

    /**
     * Handles interactions with other entities specific to the Boss.
     */
    private class BossInteractionHandler implements ICoopInteractionVisitor {
        @Override
        public void interactWith(ICoopPlayer other, boolean isCellInteraction) {
            state = State.Attacking;

        }
    }

    /**
     * Launches a BombFoe in the Boss's current orientation.
     */
    private void launchBombFoe(){
        DiscreteCoordinates targetPosition = getCurrentMainCellCoordinates().jump(getOrientation().toVector());
        BombFoe bombfoe = new BombFoe(getOwnerArea(), targetPosition);
        if (getOwnerArea().canEnterAreaCells(bombfoe, List.of(targetPosition))) {
            bombfoe.enterArea(getOwnerArea(), targetPosition);
        }
    }

    /**
     * Launches a BombFoe at a given position, used to launch BombFoes at his sides (left and right)
     * @param targetPosition the spawn position
     */
    private void launchBombFoe(DiscreteCoordinates targetPosition){
        BombFoe bombfoe = new BombFoe(getOwnerArea(), targetPosition);
        if (getOwnerArea().canEnterAreaCells(bombfoe, List.of(targetPosition))) {
            bombfoe.enterArea(getOwnerArea(), targetPosition);
        }
    }

    /**
     * Spawns 4 HellSkulls at specific positions
     */
    private void launchHellSkulls(){
        List<HellSkull> hellSkulls = new ArrayList<>();
        hellSkulls.add(new HellSkull(getOwnerArea(), RIGHT, new DiscreteCoordinates(0,6)));
        hellSkulls.add(new HellSkull(getOwnerArea(),LEFT,new DiscreteCoordinates(14,6)));
        hellSkulls.add(new HellSkull(getOwnerArea(), DOWN, new DiscreteCoordinates(6,14)));
        hellSkulls.add(new HellSkull(getOwnerArea(), DOWN, new DiscreteCoordinates(9,14)));
        for (HellSkull h : hellSkulls) {
            if (getOwnerArea().canEnterAreaCells(h, List.of(h.getCurrentMainCellCoordinates()))) {
                h.enterArea(getOwnerArea(), h.getCurrentMainCellCoordinates());
            }
        }
    }

    /**
     * This is the big Attack of the boss, spawning 3 BombFoes and 4 HellSkulls
     */
    private void bigLaunch(){
        launchBombFoe();
        launchBombFoe(getCurrentMainCellCoordinates().jump(getOrientation().hisLeft().toVector()));
        launchBombFoe(getCurrentMainCellCoordinates().jump(getOrientation().hisRight().toVector()));
        launchHellSkulls();
        // for the sake of fairness, Hearts will be added
        for(int i = 0; i < 13; i+=2){
            if (regenCount%2==1) i+=1;
            (new Heart(getOwnerArea(), new DiscreteCoordinates(1+i, 14))).enterArea(getOwnerArea(),new DiscreteCoordinates(1+i,14));
        }
    }

    @Override
    public void draw(Canvas canvas) {
        getHealth().draw(canvas);
        super.draw(canvas);

    }

    /**
     * Commands the Boss to shoot flames in a specified orientation. The orientation is given by the player when he attacks the boss
     * @param orientation the orientation in which to shoot flames
     */
    public void shootFlame(Orientation orientation){
        orientate(orientation);
        if (canFire) state = State.Firing;
    }

    @Override
    public List<DiscreteCoordinates> getFieldOfViewCells() {
        if (state == State.Attacking) {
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
                }
            }
            return FOV;
        }
    }

    public Diamond getDiamond() {return diamond;}


    @Override
    protected void dropDiamond() {
        diamond = new Diamond(getOwnerArea(), getCurrentMainCellCoordinates(), ICoop);
        diamond.enterArea(getOwnerArea(),getCurrentMainCellCoordinates());
    }

}
