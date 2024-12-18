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
import ch.epfl.cs107.play.areagame.handler.Inventory;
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

import java.awt.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static ch.epfl.cs107.icoop.actor.Damage.*;
import static ch.epfl.cs107.play.math.Orientation.*;

/**
 * A ICoopPlayer is a player for the ICoop game.
 */
<<<<<<< HEAD
public final class ICoopPlayer extends MoveableICoopEntity implements ElementalEntity, Holder, Unstoppable {
    private final static int MOVE_DURATION = 8; //To put back to normal, put 8.
=======
public final class ICoopPlayer extends MoveableICoopEntity implements ElementalEntity, Holder {
    private final static int MOVE_DURATION = 7; //To put back to normal, put 8.
>>>>>>> 11d4914e53378266b508cab7525308a97e9abeb1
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
    private ArrayList<Bomb> createdBombs = new ArrayList<>();
    private boolean switcheable = true;
    private int cooldown = 10;
    private boolean useable = true;
    private int cooldown2 = 10;
    private Staff staff;
    private State state;
    private enum State {Idle, SwordAttacking, StaffAttacking;}
    private final static int ITEM_ANIMATION_DURATION =2;
    private boolean hasOrb = false;
    private int orbDuration;
    private final ICoopInventory startInventory;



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
        startInventory = inventory.clone();


    }


    /**
     * Gets the coordinates of the cell in front of the player.
     * @return (DiscreteCoordinates): coordinates of the cell in front.
     */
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

    /**
     * Checks if the player possesses a specific item.
     * @param item (InventoryItem): the item to check.
     * @return (DiscreteCoordinates): coordinates of the cell in front.
     */
    public boolean possess(InventoryItem item) {
        return inventory.contains(item);
    }

    /**
     * Switches to the next available item in the inventory.
     */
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

    /**
     * Uses the currently selected item.
     */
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
                    Bomb explosive = new Bomb(getOwnerArea(), getCellInFront());
                    if (getOwnerArea().canEnterAreaCells(explosive, List.of(getCellInFront()))) {
                        explosive.enterArea(getOwnerArea(), getCellInFront());
                    }
                    else {inventory.addPocketItem(ICoopItem.EXPLOSIVE, 1);}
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
            case "Fire Orb":
                if (!hasOrb && (inventory.removePocketItem(ICoopItem.FIRE_ORB, 1))){
                    setInvulnerable(FIRE, 240); // the duration is equivalent to 10 seconds
                    orbDuration = 240;
                    hasOrb = true;
                    health.setColor(new Color(196,61,60));
                }
                break;
            case "Water Orb":
                if (!hasOrb && (inventory.removePocketItem(ICoopItem.WATER_ORB, 1))){
                    setInvulnerable(WATER, 240);
                    orbDuration = 240;
                    hasOrb = true;
                    health.setColor(new Color(2,71,144));
                }
                break;

        }

    }

    /**
     * Gets the currently selected item.
     * @return (ICoopItem): the current item.
     */
    public ICoopItem getCurrentItem() {
        return currentItem;
    }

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

        if (hasOrb){
            orbDuration--;
            if (orbDuration<=0){
                hasOrb = false;
                health.setColor(Color.GREEN);
            }
        }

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

    /**
     * Handles taking damage by the player.
     * @param type (Damage): the type of damage.
     * @param damage (int): the amount of damage.
     */
    public void takeAHit(Damage type, int damage){
        if ((!isVulnerable)&&((this.damageType== type) || this.damageType == ALL));
        else{
            health.decrease(damage);
            tookAHit = true;
        }
    }


    /**
     * Sets the player to be invulnerable for a given duration.
     * @param damageType (Damage): the type of damage the player is invulnerable to.
     * @param duration (int): duration of invulnerability.
     */
    public void setInvulnerable(Damage damageType, int duration) {
        isVulnerable = false;
        this.damageType = damageType;
        invulnerabilityDuration = duration;
    }

    /**
     * Checks if the player is dead.
     * @return (boolean): True if the player is dead, False otherwise.
     */
    public boolean isDead() {return health.isOff();}

    /**
     * Resets the player's health to maximum.
     */
    public void resetHealth(){ health.resetHealth();}

    /**
     * When picking up a staff from a chest, so that the staff becomes the player's possession
     * @param s: the staff picked up
     */
    public void setStaff( Staff s){staff = s;}

    /**
     * @return the current instance of Player(only accessible in the Handler)
     */
    private ICoopPlayer getPlayer(){return this;}
    /**
     * Creates animations for the player.
     */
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

    /**
     * Resets the player's orientation to DOWN.
     */
    public void resetOrientation(){
        this.orientate(Orientation.DOWN);
    }



    /**
     * Handles interactions with other objects.
     * @param other (Interactable): the object to interact with.
     * @param isCellInteraction (boolean): indicates if it's a cell interaction.
     */
    @Override
    public void interactWith(Interactable other, boolean isCellInteraction){
        other.acceptInteraction(handler, isCellInteraction );
    }

    /**
     * Handles interactions with other entities in the game area.
     * Delegates the interaction logic to a visitor object implementing {@code ICoopInteractionVisitor}.
     *
     * @param v                 the visitor object handling the interaction
     * @param isCellInteraction whether the interaction occurs at the cell level
     */
    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction){
        if (v==null);
        else ((ICoopInteractionVisitor) v).interactWith (this, isCellInteraction );
    }

    private class ICoopPlayerInteractionHandler implements ICoopInteractionVisitor {
        /**
         * Interacts with a Door object. If the door is "on", it updates the state to indicate a change of area.
         *
         * @param other The Door object being interacted with.
         * @param isCellInteraction Boolean flag indicating if the interaction is through the cell or not.
         */
        @Override
        public void interactWith(Door other, boolean isCellInteraction) {
            if (other.isOn()) {
                changeArea = true;
                passingDoor = other;
            }

        }
        /**
         * Interacts with a Bomb object. If not a cell interaction, it activates the bomb if immunity is not active.
         * If it is a cell interaction, it adds the bomb to the inventory if possible and collects the bomb.
         *
         * @param other The Bomb object being interacted with.
         * @param isCellInteraction Boolean flag indicating if the interaction is through the cell or not.
         */
        @Override
        public void interactWith(Bomb other, boolean isCellInteraction) {
            if (!isCellInteraction) {
                if (!other.immunity()) {
                    other.activate();
                }
            } else  {
                if(inventory.addPocketItem(ICoopItem.EXPLOSIVE, 1)){
                    other.collect();}

            }
        }
        /**
         * Interacts with a Staff object. If the staff element matches the player's element, it adds the staff to
         * the inventory and collects it. It also stores the appropriate staff type in the inventory (Water or Fire).
         *
         * @param other The Staff object being interacted with.
         * @param isCellInteraction Boolean flag indicating if the interaction is through the cell or not.
         */
        @Override
        public void interactWith(Staff other, boolean isCellInteraction) {
            if (other.element() == element()) {
                staff = other;
                if (element()) inventory.addPocketItem(ICoopItem.WATER_STAFF, 1);
                else inventory.addPocketItem(ICoopItem.FIRE_STAFF, 1);
                other.collect();
            }
        }

        /**
         * Interacts with an Orb object. If the orb element matches the player's element, it adds the orb to the inventory
         * and sets a dialog based on the element type (Water or Fire).
         *
         * @param other The Orb object being interacted with.
         * @param isCellInteraction Boolean flag indicating if the interaction is through the cell or not.
         */
        @Override
        public void interactWith( Orb other, boolean isCellInteraction){
            if (other.element() == element()) {
                if (element()) {inventory.addPocketItem(ICoopItem.WATER_ORB, 1);
                    other.setDialog();}
                else {inventory.addPocketItem(ICoopItem.FIRE_ORB, 1);
                    other.setDialog();}
                other.collect();
            }
        }

        /**
         * Interacts with a Key object. If the player's element matches the key's element, the key is collected.
         *
         * @param other The Key object being interacted with.
         * @param isCellInteraction Boolean flag indicating if the interaction is through the cell or not.
         */
        @Override
        public void interactWith(Key other, boolean isCellInteraction) {
            if (element == other.element()) other.collect();
        }
        /**
         * Interacts with a Heart object. Collects the heart and increases the player's health by 1.
         *
         * @param other The Heart object being interacted with.
         * @param isCellInteraction Boolean flag indicating if the interaction is through the cell or not.
         */
        @Override
        public void interactWith(Heart other, boolean isCellInteraction){
            other.collect();
            health.increase(1);
        }

        /**
         * Interacts with a PressurePlate object. Activates the pressure plate.
         *
         * @param other The PressurePlate object being interacted with.
         * @param isCellInteraction Boolean flag indicating if the interaction is through the cell or not.
         */
        @Override
        public void interactWith( PressurePlate other, boolean isCellInteraction){
            other.activate();
        }


        /**
         * Interacts with a Foe object. If the player is in a SwordAttacking state, the foe takes damage.
         * Additionally, if the foe is a Boss, the boss shoots a flame in the opposite direction of the player's orientation.
         *
         * @param other The Foe object being interacted with.
         * @param isCellInteraction Boolean flag indicating if the interaction is through the cell or not.
         */
        @Override
        public void interactWith(Foe other, boolean isCellInteraction){
            if (state == State.SwordAttacking) {
                other.takeDamage(PHYSICAL, 1);
                if (other instanceof Boss) ((Boss)other).shootFlame(getOrientation().opposite());
            }
        }

        /**
         * Interacts with a MainDoor object. Launches a dialog and starts the door's cooldown.
         *
         * @param other The MainDoor object being interacted with.
         * @param isCellInteraction Boolean flag indicating if the interaction is through the cell or not.
         */
        @Override
        public void interactWith( MainDoor other, boolean isCellInteraction){
            other.launchDialog();
            other.startCoolDown();
        }

        /**
         * Interacts with a Chest object. Opens the chest and collects any items inside. Each item is collected by the player
         * and added to their inventory.
         *
         * @param other The Chest object being interacted with.
         * @param isCellInteraction Boolean flag indicating if the interaction is through the cell or not.
         */
        @Override
        public void interactWith(Chest other, boolean isCellInteraction) {
            other.open();
            List<ICoopCollectable> itemsInChest = other.getItems();
            for (ICoopCollectable item : itemsInChest) {
                item.collect(getPlayer(), inventory, element);

            }
        }

        /**
         * Interacts with a Diamond object. Publishes and collects the diamond.
         *
         * @param other The Diamond object being interacted with.
         * @param isCellInteraction Boolean flag indicating if the interaction is through the cell or not.
         */
        @Override
        public void interactWith(Diamond other, boolean isCellInteraction) {
            other.publish();
            other.collect();
        }
    }

    /**
     * Returns the elemental affinity of the player.
     *
     * @return {true} if the player's element is water, {false} if fire
     */
    public boolean element(){ return element;}


    /**
     * Determines if the player has triggered a transition to a different area.
     * When called, this method resets the change area flag.
     * @return {true} if an area change was triggered, {false} otherwise
     */
    public boolean changeArea() {
        if (changeArea){
            changeArea = false;
            resetMotion();
            return true;
        }
        else return false;
    }




    /**
     * Retrieves the door through which the player is transitioning to another area.
     * @return the {Door} object representing the door being passed
     */
    public Door getPassingDoor() { return passingDoor; }




    /**
     * Determines whether the player wishes to interact with the environment
     * or trigger an action (e.g., using an item or attacking).
     * This method checks the player's state and keyboard inputs.
     *
     * @return {true} if the player wants to interact, {false} otherwise
     */
    @Override
    public boolean wantsViewInteraction() {
        if (state==State.SwordAttacking) return true;
        Keyboard keyboard = getOwnerArea().getKeyboard();
        return keyboard.get(keys.useItem()).isDown();
    }

    public ICoopInventory getInventory(){
        return inventory;
    }

    public void setInventory(ICoopInventory inventory){ this.inventory = inventory.clone();}

    public ICoopInventory getStartInventory(){return startInventory;}






}


