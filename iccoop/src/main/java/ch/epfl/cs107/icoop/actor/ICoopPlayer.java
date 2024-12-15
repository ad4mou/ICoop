package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.KeyBindings;
import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.icoop.handler.ICoopInventory;
import ch.epfl.cs107.icoop.handler.ICoopItem;
import ch.epfl.cs107.icoop.handler.ICoopPlayerStatusGUI;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.actor.Interactor;
import ch.epfl.cs107.play.areagame.actor.MovableAreaEntity;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.areagame.handler.Inventory.Holder;
import ch.epfl.cs107.play.areagame.handler.InventoryItem;
import ch.epfl.cs107.play.engine.actor.*;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.Transform;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.window.Button;
import ch.epfl.cs107.play.window.Canvas;
import ch.epfl.cs107.play.window.Keyboard;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static ch.epfl.cs107.icoop.actor.Damage.*;
import static ch.epfl.cs107.play.math.Orientation.*;

/**
 * A ICoopPlayer is a player for the ICoop game.
 */
public final class ICoopPlayer extends MovableAreaEntity implements ElementalEntity, Interactor, Holder {
    private final static int MOVE_DURATION = 5; //To put back to normal, put 8.
    final static int ANIMATION_DURATION = 4;
    private KeyBindings.PlayerKeyBindings keys;
    private String prefix;
    private boolean element;
    private OrientedAnimation currentAnimation;
    private OrientedAnimation[] animations = new OrientedAnimation[4];
    private boolean changeArea = false;
    private Door passingDoor;
    private final ICoopPlayerInteractionHandler handler = new ICoopPlayerInteractionHandler();
    private static final int MAX_LIFE = 5;
    private boolean isVulnerable = true;
    private int invulnerabilityDuration;
    private Health health;
    private boolean tookAHit = false;
    private Damage damageType;
    private boolean immunity = false;
    private ICoopInventory inventory;
    private int currentItemIndex = 0;
    private ICoopItem[] itemOrder = ICoopItem.values();
    private ICoopItem currentItem;
    private ICoopPlayerStatusGUI statusGUI;
    private ArrayList<Explosif> createdBombs = new ArrayList<>();
    private boolean switcheable = true;
    private int cooldown = 10;
    private boolean useable = true;
    private int cooldown2 = 10;
    private Staff staff;
    private State state;
    private enum State {Idle, SwordAttacking, StaffAttacking;}
    private final static int ITEM_ANIMATION_DURATION =2;



    /**
     * @param a : True stands for water, False for Fire.
     */

    public void element(boolean a) {

        if (a) {
            element = a;
            keys = KeyBindings.BLUE_PLAYER_KEY_BINDINGS;
            prefix = "icoop/player2";

        } else {
            element = a;
            keys = KeyBindings.RED_PLAYER_KEY_BINDINGS;
            prefix = "icoop/player";
        }
    }

    /**
     * @param owner       (Area) area to which the player belong
     * @param orientation (Orientation) the initial orientation of the player
     * @param coordinates (DiscreteCoordinates) the initial position in the grid
     * @param element     indicates if it is Blue Player (True) or Red Player (False).
     */

    public ICoopPlayer(Area owner, Orientation orientation, DiscreteCoordinates coordinates, boolean element) {
        super(owner, orientation, coordinates);
        element(element);

        createAnimations();
        health = new Health(this, Transform.I.translated(0, 1.75f), MAX_LIFE,
                true);
        resetMotion();
        inventory = new ICoopInventory();
        inventory.addPocketItem(ICoopItem.SWORD, 1);
        inventory.addPocketItem(ICoopItem.EXPLOSIVE, 1);
        currentItem = itemOrder[0];
        state = State.Idle;
        currentAnimation = animations[0];


    }

    public DiscreteCoordinates getCellInFront(){
        Vector target = getPosition();
        int targetX = (int) target.getX();
        int targetY = (int) target.getY();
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
        return new DiscreteCoordinates(targetX,targetY);
    }

    public boolean possess(InventoryItem item) {
        return inventory.contains(item);
    }

    public void switchItem() {
        int temp = currentItemIndex;
        for (int i = 1; i <= itemOrder.length; i++) {
            currentItemIndex = ((temp + i) % itemOrder.length);
            if (possess(itemOrder[currentItemIndex])) {
                currentItem = itemOrder[currentItemIndex];
                return;
            }
        }
    }


    public void useItem() {
        switch (currentItem.getName()) {
            case "Sword":
                if (state == State.Idle) {
                        state = State.SwordAttacking;
                        currentAnimation = animations[1];
                }
                break;
            case "Explosive":
                if (inventory.removePocketItem(ICoopItem.EXPLOSIVE, 1)) {
                    Explosif explosive = new Explosif(getOwnerArea(), getCellInFront());
                    if (getOwnerArea().canEnterAreaCells(explosive, List.of(getCellInFront()))) {
                        createdBombs.add(explosive);
                        explosive.enterArea(getOwnerArea(), getCellInFront());
                    } else {
                        System.out.println("Impossible de placer un explosif ici !");
                        inventory.addPocketItem(ICoopItem.EXPLOSIVE, 1);
                    }
                } else {
                    System.out.println("Plus de munitions.");
                }
                break;
            case "Fire Staff":
                if (state == State.Idle ) {
                    currentAnimation = animations[3];
                    state = State.StaffAttacking;
                }
                break;
            case "Water Staff":
                if (state == State.Idle) {
                    currentAnimation = animations[2];
                    state = State.StaffAttacking;
                }
                break;

        }

    }

    public ICoopItem getCurrentItem() {
        return currentItem;

    }



    public ArrayList<Explosif> getCreatedBombs() { return createdBombs;}

    /**
     * @param deltaTime elapsed time since last update, in seconds, non-negative
     */
    @Override
    public void update(float deltaTime) {
        Keyboard keyboard = getOwnerArea().getKeyboard();

        moveIfPressed(Orientation.LEFT, keyboard.get(keys.left()));
        moveIfPressed(UP, keyboard.get(keys.up()));
        moveIfPressed(RIGHT, keyboard.get(keys.right()));
        moveIfPressed(DOWN, keyboard.get(keys.down()));

        if (keyboard.get(keys.switchItem()).isDown()) {
            if (switcheable) {
                switcheable = false;
                cooldown = 10;
                switchItem();
            }
        }
        if (!switcheable) {
            if (cooldown > 0) {
                cooldown--;
            } else {
                switcheable = true;
            }
        }

        if (keyboard.get(keys.useItem()).isDown()) {
            if (useable) {
                useable = false;
                cooldown2 = 10;
                useItem();
            }
        }
        if (!useable) {
            if (cooldown2 > 0) {
                cooldown2--;
            } else {
                useable = true;
            }
        }
        if (!isVulnerable){
            invulnerabilityDuration--;
            if (invulnerabilityDuration <=0) {
                isVulnerable = true;
                immunity = false;
            }
        }

        if (tookAHit){
            setInvulnerable(ALL,20);
            tookAHit = false;
            immunity = true;
        }

        switch (state) {
            case Idle:
                if (isDisplacementOccurs()) currentAnimation.update(deltaTime);
                else currentAnimation.reset();
                break;
            case SwordAttacking:
                currentAnimation.update(deltaTime);
                if (currentAnimation.isCompleted()) {
                    currentAnimation.reset();
                    currentAnimation = animations[0];
                    state = State.Idle;
                }
                break;
            case StaffAttacking:
                currentAnimation.update(deltaTime);
                if (currentAnimation.isCompleted()) {
                    currentAnimation.reset();
                    staff.shoot(getOwnerArea(),getCurrentMainCellCoordinates(), getOrientation());
                    currentAnimation = animations[0];
                    state = State.Idle;
                }
                break;

        }

        super.update(deltaTime);
    }

    /**
     * Orientate and Move this player in the given orientation if the given button is down
     *
     * @param orientation (Orientation): given orientation, not null
     * @param b           (Button): button corresponding to the given orientation, not null
     */
    private void moveIfPressed(Orientation orientation, Button b) {
        if (b.isDown()) {
            if (!isDisplacementOccurs()) {
                orientate(orientation);
                move(MOVE_DURATION);
            }
        }
    }


    public void takeAHit(int damage, Damage damageType){
        if ((!isVulnerable)&&((this.damageType== damageType) || this.damageType == ALL));
        else{
            health.decrease(damage);
            tookAHit = true;
        }

    }


    public void setInvulnerable(Damage damageType, int duration) {
        isVulnerable = false;
        this.damageType = damageType;
        invulnerabilityDuration = duration;
    }

    public void setInvulnerable(Damage damageType) {
        isVulnerable = false;
        this.damageType = damageType;
    }

    public boolean isDead() {return health.isOff();}

    public boolean isInvulnerable(){return !isVulnerable; }

    public Damage getDamageType(){ return damageType; }

    public void resetHealth(){ health.resetHealth();}


    private void createAnimations() {

        final Orientation[] orders = {DOWN, RIGHT, UP, LEFT};
        animations[0] = new OrientedAnimation(prefix, ANIMATION_DURATION, this,
                new Vector(0, 0), orders, 4, 1, 2, 16, 32,
                true);

        final Orientation [] orders2 = { DOWN , UP , RIGHT , LEFT };
        animations[1] = new OrientedAnimation(prefix + ".sword", ITEM_ANIMATION_DURATION,
                this, new Vector ( -.5f , 0), orders2, 4, 2, 2, 32, 32);

        animations[2] = new OrientedAnimation ( prefix+".staff_water" , ITEM_ANIMATION_DURATION , this ,
                new Vector ( -.5f , -.20f) , orders2 , 4, 2, 2, 32 , 32);
        animations[3] = new OrientedAnimation ( prefix+ ".staff_fire" , ITEM_ANIMATION_DURATION , this ,
                new Vector ( -.5f , -.20f), orders2 , 4, 2, 2, 32 , 32);
    }
    /**
     * @param canvas target, not null
     */
    @Override
    public void draw(Canvas canvas) {
        if (immunity){
            if (invulnerabilityDuration%2==0){
                currentAnimation.draw(canvas);
            }
        }
        else {currentAnimation.draw(canvas);}
        health.draw(canvas);
        statusGUI = new ICoopPlayerStatusGUI(this, !element);
        statusGUI.draw(canvas);

    }


    public void resetOrientation(){
        this.orientate(Orientation.DOWN);
    }

    @Override
    public void interactWith(Interactable other, boolean isCellInteraction){
        other.acceptInteraction(handler, isCellInteraction );
    }

    @Override
    public boolean takeCellSpace() {
        return true;
    }

    @Override
    public boolean isCellInteractable() {
        return true;
    }

    @Override
    public boolean isViewInteractable() {
        return true;
    }

    @Override
    public List<DiscreteCoordinates> getCurrentCells() {
        return Collections.singletonList(getCurrentMainCellCoordinates());
    }

    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction){
        if (v==null);
        else ((ICoopInteractionVisitor) v).interactWith (this, isCellInteraction );
    }

    private class ICoopPlayerInteractionHandler implements ICoopInteractionVisitor {
        @Override
        public void interactWith(Door other, boolean isCellInteraction) {
            if (other.isOn()) {
                changeArea = true;
                passingDoor = other;
            }

        }
        @Override
        public void interactWith( Explosif other, boolean isCellInteraction) {
            if ((!isCellInteraction)&&(!other.immunity())) {
                other.activate();
            }
            if (isCellInteraction) {
                if (inventory.addPocketItem(ICoopItem.EXPLOSIVE,1)) other.collect();

            }
        }
        @Override
        public void interactWith(Staff other, boolean isCellInteraction) {
            if (other.element() == element()) {
                staff = other;
                if (element()) inventory.addPocketItem(ICoopItem.WATER_STAFF, 1);
                else inventory.addPocketItem(ICoopItem.FIRE_STAFF, 1);
                other.collect();
            }
        }

        @Override
        public void interactWith( Orb other, boolean isCellInteraction){
            if (other.element()==element()){
                other.collect();
                if (element()) {
                    setInvulnerable(WATER, 100);
                    other.setDialog();
                }
                else{
                    setInvulnerable(FIRE, 100);
                    other.setDialog();
                }

            }
        }

        @Override
        public void interactWith(Key other, boolean isCellInteraction) {
            other.collect(element);
        }
        @Override
        public void interactWith(Heart other, boolean isCellInteraction){
            other.collect();
            health.increase(1);
        }

        @Override
        public void interactWith( PressurePlate other, boolean isCellInteraction){
            other.activate();
        }

        @Override
        public void interactWith(Foe other, boolean isCellInteraction){
            if (state == State.SwordAttacking) {
                //if (currentAnimation.isCompleted())
                other.takeDamage(PHYSICAL, 1);
            }


        }
        @Override
        public void interactWith( MainDoor other, boolean isCellInteraction){
            other.launchDialog();
            other.startCoolDown();
        }


    }

    public boolean element(){ return element;}
    /**
     * makes the player entering a given area
     * @param area     (Area):  the area to be entered, not null
     * @param position (DiscreteCoordinates): initial position in the entered area, not null
     */
    public void enterArea(Area area, DiscreteCoordinates position) {
        area.registerActor(this);
        setOwnerArea(area);
        setCurrentPosition(position.toVector());
        resetMotion();
    }
    /**
     * Leave an area by unregister this player
     */
    public void leaveArea() {getOwnerArea().unregisterActor(this);}

    public boolean changeArea() {
        if (changeArea){
            changeArea = false;
            return true;
        }
        else return false;
    }

    public Door getPassingDoor() { return passingDoor; }


    @Override
    public boolean wantsViewInteraction() {
        if (state==State.SwordAttacking) return true;
        Keyboard keyboard = getOwnerArea().getKeyboard();
        return keyboard.get(keys.useItem()).isDown();
    }

    @Override
    public boolean wantsCellInteraction() {return true;}

    @Override
    public List<DiscreteCoordinates> getFieldOfViewCells() {
        return Collections.singletonList (getCurrentMainCellCoordinates().jump(getOrientation().toVector()));
    }

}


