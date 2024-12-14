package ch.epfl.cs107.icoop.actor;

/*
 *	Author:      Adam
 */

import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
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
import static java.lang.Math.abs;

public class BombFoe extends Foe{
    private static final int MAX_HEALTH = 2;
    private static final int MAX_INACTION = 24;
    private boolean inactive= false;
    private int inactionTimer;
    private int speedFactor = 3;
    private static final int MIN_PROTECTION = 72;
    private static final int MAX_PROTECTION = 120;
    private int protectionTimer;
    private boolean startProtection = false;
    private State state;
    private BombFoeInteractionHandler handler = new BombFoeInteractionHandler();
    final Vector anchor = new Vector(-0.5f, 0);
    final Orientation[] orders = {DOWN , RIGHT , UP, LEFT};
    private ICoopPlayer target;
    private ArrayList<Explosif> createdBombs = new ArrayList<>();


    private enum State{
        Idle, Protecting, Attacking;
    }



    public BombFoe (Area owner, DiscreteCoordinates coordinates){
        super(owner, DOWN, coordinates, 2, Damage.PHYSICAL, Damage.FIRE);
        state = State.Idle;
        setAnimation(new OrientedAnimation("icoop/bombFoe", ANIMATION_DURATION / 3, this, anchor,
                orders, 4, 2, 2, 32, 32, true));

    }

    public void update(float deltaTime){
        if (!isDead()) {
            if (inactive) {
                inactionTimer--;
                if (inactionTimer <= 0) {
                    inactive = false;
                }

            } else {
                switch (state) {
                    case Idle:
                        if (!isDisplacementOccurs()) {
                            randomMove();
                            inactive = true;
                            inactionTimer = RandomGenerator.getInstance().nextInt(MAX_INACTION);

                        }

                        break;
                    case Protecting:
                        if (startProtection) {
                            protectionTimer = RandomGenerator.getInstance().nextInt(MIN_PROTECTION, MAX_PROTECTION);

                            setAnimation(new OrientedAnimation("icoop/bombFoe.protecting", ANIMATION_DURATION / 3, this,
                                    anchor, orders, 4, 2, 2, 32, 32, false));
                            getAnimation().update(deltaTime);
                            speedFactor = 1;
                            startProtection = false;
                        }
                        protectionTimer--;
                        if (protectionTimer <= 0) {
                            setAnimation(new OrientedAnimation("icoop/bombFoe", ANIMATION_DURATION / 3, this, anchor,
                                    orders, 4, 2, 2, 32, 32, true));
                            speedFactor = 3;
                            state = State.Idle;
                        }


                        break;
                    case Attacking:
                        speedFactor = 4;
                        targetedMove();
                        if (DiscreteCoordinates.distanceBetween(target.getCurrentMainCellCoordinates(), getCurrentMainCellCoordinates()) < 3) {
                            lauchBomb();
                            startProtection = true;
                            state = State.Protecting;
                        }
                        break;

                }

                if (isDisplacementOccurs()) {
                    getAnimation().update(deltaTime);
                } else {
                    getAnimation().reset();
                }
                super.update(deltaTime);
            }
        }else leaveArea();
    }

    private void randomMove(){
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

    private void targetedMove(){
        DiscreteCoordinates player = target.getCurrentMainCellCoordinates();
        DiscreteCoordinates BombFoe = getCurrentMainCellCoordinates();

        Vector a = player.toVector().sub(BombFoe.toVector());
        float deltaX =  a.x;
        float deltaY =  a.y;
        if (abs(deltaX) > abs(deltaY)) {
            orientate(Orientation.fromVector(new Vector(deltaX, 0)));
        }
        else if (abs(deltaX) < abs(deltaY)) {
            orientate(Orientation.fromVector(new Vector(0, deltaY)));
        }
        move(ANIMATION_DURATION / speedFactor);
    }

    private void lauchBomb(){
        Vector currentPosition = getPosition();
        int targetX = (int) currentPosition.x;
        int targetY = (int) currentPosition.y;

        switch (getOrientation()) {
            case UP:
                targetY += 1;
                break;
            case DOWN:
                targetY -= 1;
                break;
            case LEFT:
                targetX -= 1;
                break;
            case RIGHT:
                targetX += 1;
                break;
            default:
                break;
        }
        DiscreteCoordinates targetPosition = new DiscreteCoordinates(targetX, targetY);
        List<DiscreteCoordinates> targetPositions = Collections.singletonList(targetPosition);
        Explosif bomb = new Explosif(getOwnerArea(), targetPosition);
        if (getOwnerArea().canEnterAreaCells(bomb, targetPositions)) {
            bomb.enterArea(getOwnerArea(), targetPosition);
            bomb.activate();
            createdBombs.add(bomb);
        }

    }

    @Override
    public void draw(Canvas canvas) {
        if (!isDead()) {
            getHealth().draw(canvas);
            super.draw(canvas);
        }

    }

    @Override
    public List<DiscreteCoordinates> getFieldOfViewCells() {
        if (state == State.Attacking){
            return Collections.singletonList (getCurrentMainCellCoordinates().jump(getOrientation().toVector()));
        }
        else {
            List<DiscreteCoordinates> FOV = new ArrayList<>();
            DiscreteCoordinates currentCell = getCurrentMainCellCoordinates();
            FOV.add(currentCell);
            for (int i=1; i<=8; i++){
                switch (getOrientation()) {
                    case UP:
                        //FOV.add(currentCell.jump(new Vector(currentCell.x, currentCell.y + i)));
                        FOV.add(new DiscreteCoordinates(currentCell.x,currentCell.y+i));
                        break;
                    case DOWN:
                        //FOV.add(currentCell.jump(new Vector(currentCell.x, currentCell.y - i)));
                        FOV.add(new DiscreteCoordinates(currentCell.x,currentCell.y-i));
                        break;
                    case LEFT:
                        //FOV.add(currentCell.jump(new Vector(currentCell.x - i, currentCell.y)));
                        FOV.add(new DiscreteCoordinates(currentCell.x-i,currentCell.y));
                        break;
                    case RIGHT:
                        //FOV.add(currentCell.jump(new Vector(currentCell.x + i, currentCell.y)));
                        FOV.add(new DiscreteCoordinates(currentCell.x+i,currentCell.y));
                        break;
                    default :
                        break;
                }
            }
            return FOV;
        }

    }

    public ArrayList<Explosif> getCreatedBombs() { return createdBombs;}

    public void interactWith(Interactable other, boolean isCellInteraction){
        other.acceptInteraction(handler, isCellInteraction);
    }


    private class BombFoeInteractionHandler implements ICoopInteractionVisitor {
        @Override
        public void interactWith(ICoopPlayer other, boolean isCellInteraction) {
            if (state == State.Protecting);
            else {
                state = State.Attacking;
                target = other;


            }


        }
    }


    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction){
        if (v==null);
        else ((ICoopInteractionVisitor) v).interactWith (this, isCellInteraction );
    }


    @Override
    public boolean wantsCellInteraction(){ return false; }

    @Override
    public boolean wantsViewInteraction(){ return true ; }

    public void enterArea(Area area, DiscreteCoordinates position) {
        area.registerActor(this);
        setOwnerArea(area);
        setCurrentPosition(position.toVector());
    }
}


