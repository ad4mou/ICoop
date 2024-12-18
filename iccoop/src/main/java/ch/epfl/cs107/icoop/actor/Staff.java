package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.icoop.handler.ICoopInventory;
import ch.epfl.cs107.icoop.handler.ICoopItem;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.Actor;
import ch.epfl.cs107.play.engine.actor.Animation;
import ch.epfl.cs107.play.engine.actor.OrientedAnimation;
import ch.epfl.cs107.play.engine.actor.RPGSprite;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.RegionOfInterest;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.window.Canvas;

import java.util.List;

public class Staff  extends ElementalItem{
    private static final int ANIMATION_DURATION = 32;
    private static final int ANIMATION_FRAMES = 8;
    private Animation animation;


    /**
     * Constructs a new Staff object in the specified area at the given position with the specified element.
     * The staff can either be a water staff or a fire staff.
     *
     * @param area     The area where the staff will be placed (cannot be null).
     * @param position The coordinates of the staff within the area (cannot be null).
     * @param element  The type of element for the staff (water or fire).
     */
    public Staff(Area area, DiscreteCoordinates position, boolean element) {
        super(area, position, element);
        String spriteName;
        if (element) spriteName = "icoop/staff_water";
        else spriteName = "icoop/staff_fire";
        RPGSprite[] sprites = new RPGSprite[8];
        for (int i = 0; i < 8; i++) {
            sprites[i] = new RPGSprite(spriteName , 2, 2, this ,
                        new RegionOfInterest(i * 32, 0, 32, 32), new Vector(-0.5f, 0));}
        animation = new Animation ( ANIMATION_DURATION /ANIMATION_FRAMES , sprites );
    }
    /**
     * Constructor for chest items(that do not need coordinates of their own
     * @param area of belonging
     */
    public Staff(Area area, boolean element){ this(area, new DiscreteCoordinates(0,0), element);}


    /**
     * Updates the staff's animation. This method is called every frame.
     *
     * @param deltaTime The time elapsed since the last update.
     */
    @Override
    public void update(float deltaTime) {
        animation.update(deltaTime);
        super.update(deltaTime);
    }

    /**
     * Draws the staff on the canvas.
     * The staff is only drawn if it is not collected.
     *
     * @param canvas The canvas to draw the staff on (cannot be null).
     */
    public void draw(Canvas canvas){
        if (!isCollected()) animation.draw(canvas);
    }


    /**
     * Collects the staff. If the correct element is passed, the staff is added to the player's inventory.
     * The staff can either be a water staff or a fire staff.
     *
     * @param inventory The inventory where the staff should be added (cannot be null).
     * @param element   The type of element for the staff (water or fire).
     */
    @Override
    public void collect(ICoopPlayer player, ICoopInventory inventory, boolean element) {
        if (element() == element) {
            player.setStaff(this);
            if (element()) inventory.addPocketItem(ICoopItem.WATER_STAFF, 1);
            else inventory.addPocketItem(ICoopItem.FIRE_STAFF, 1);
            super.collect();
        }
    }


    /**
     * Shoots a ball in the given orientation. The ball will be placed at the target position based on the staff's orientation.
     *
     * @param area       The area in which the ball will be shot (cannot be null).
     * @param position   The current position of the staff (cannot be null).
     * @param orientation The orientation in which the staff is shooting.
     */
    public void shoot(Area area, DiscreteCoordinates position, Orientation orientation) {
        DiscreteCoordinates targetPosition = position.jump(orientation.toVector());
        Ball ball = new Ball(area, orientation, targetPosition, 1, element());
        if (area.canEnterAreaCells(ball, List.of(targetPosition))) {
            ball.enterArea(area, targetPosition);
        }
    }


    /**
     * Accepts an interaction with the staff. This method handles interactions between the staff and other entities in the game.
     *
     * @param v                The visitor interacting with the staff (cannot be null).
     * @param isCellInteraction A boolean indicating whether the interaction is cell-based.
     */
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction){
        if (v==null);
        else ((ICoopInteractionVisitor) v).interactWith (this, isCellInteraction );
    }

}
