package ch.epfl.cs107.icoop.actor;

/*
 *	Author:      Adam
 */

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
    private ArrayList<Bomb> createdBombs = new ArrayList<>();


    private enum State{
        Idle, Protecting, Attacking;
    }

    /**
     * Creates a new BombFoe actor in the given area at the specified coordinates.
     * Initializes the BombFoe's animation and sets its state to Idle.
     *
     * @param owner the area where the BombFoe will be placed
     * @param coordinates the initial position of the BombFoe in the area
     */
    public BombFoe (Area owner, DiscreteCoordinates coordinates){
        super(owner, DOWN, coordinates, 2, Damage.PHYSICAL, Damage.FIRE);
        state = State.Idle;
        setAnimation(new OrientedAnimation("icoop/bombFoe", ANIMATION_DURATION / 3, this, anchor,
                orders, 4, 2, 2, 32, 32, true));

    }

    /**
     * Updates the BombFoe's state, including random movement, attacking, and protection.
     * The BombFoe can also create bombs when in the attacking state.
     *
     * @param deltaTime the time elapsed since the last update
     */
    public void update(float deltaTime){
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

            super.update(deltaTime);
        }
    }

    /**
     * Makes the BombFoe move randomly within the area.
     * The BombFoe will change its orientation and move a short distance.
     */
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

    /**
     * Makes the BombFoe move toward the player.
     * The movement is determined by the relative position of the player.
     */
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

    /**
     * Launches a bomb towards a target position based on the BombFoe's current orientation.
     * The bomb is created and added to the area if it can be placed at the target position.
     */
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
        Bomb bomb = new Bomb(getOwnerArea(), targetPosition);
        if (getOwnerArea().canEnterAreaCells(bomb, targetPositions)) {
            bomb.enterArea(getOwnerArea(), targetPosition);
            bomb.activate();
            createdBombs.add(bomb);
        }

    }

    /**
     * Draws the BombFoe and its health on the canvas.
     *
     * @param canvas the canvas on which to draw
     */
    @Override
    public void draw(Canvas canvas) {
        getHealth().draw(canvas);
        super.draw(canvas);

    }


    /**
     * Returns the cells that the BombFoe can see depending on its current state.
     * In the Attacking state, it sees the cell in front of it, otherwise, it sees the cells in its field of view.
     *
     * @return a list of cells that the BombFoe can see
     */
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

    /**
     * Returns the list of bombs created by the BombFoe.
     *
     * @return the list of created bombs
     */
    public ArrayList<Bomb> getCreatedBombs() { return createdBombs;}

    /**
     * Handles interactions with other interactable entities.
     *
     * @param other the other interactable entity
     * @param isCellInteraction indicates if it's a cell interaction
     */
    public void interactWith(Interactable other, boolean isCellInteraction){
        other.acceptInteraction(handler, isCellInteraction);
    }


    private class BombFoeInteractionHandler implements ICoopInteractionVisitor {

        /**
         * This method handles the interaction between the BombFoe and an ICoopPlayer.
         * If the BombFoe is in the "Protecting" state, no action is taken.
         * If the BombFoe is not in the "Protecting" state, it changes its state to "Attacking"
         * and sets the ICoopPlayer as the target of the BombFoe.
         *
         * @param other The ICoopPlayer interacting with the BombFoe
         * @param isCellInteraction A boolean indicating if the interaction is related to a cell (not used here)
         */
        @Override
        public void interactWith(ICoopPlayer other, boolean isCellInteraction) {
            if (state == State.Protecting);
            else {
                state = State.Attacking;
                target = other;


            }


        }
    }





    /**
     * Determines whether the BombFoe wants cell interaction.
     *
     * @return false, as the BombFoe does not want cell interaction
     */
    @Override
    public boolean wantsCellInteraction(){ return false; }

    /**
     * Determines whether the BombFoe wants view interaction.
     *
     * @return true, as the BombFoe does want view interaction
     */
    @Override
    public boolean wantsViewInteraction(){ return true ; }

    /**
     * Enters the specified area at the given position.
     *
     * @param area the area to enter
     * @param position the position to enter the area at
     */
    public void enterArea(Area area, DiscreteCoordinates position) {
        area.registerActor(this);
        setOwnerArea(area);
        setCurrentPosition(position.toVector());
    }
}


