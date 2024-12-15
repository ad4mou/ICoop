package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.actor.AreaEntity;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.actor.Interactor;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.area.AreaBehavior;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.Actor;
import ch.epfl.cs107.play.engine.actor.Animation;
import ch.epfl.cs107.play.engine.actor.Entity;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.Positionable;
import ch.epfl.cs107.play.window.Canvas;
import ch.epfl.cs107.icoop.actor.Damage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class Explosif extends ICoopCollectable implements Interactor {

    private int timer;
    private boolean isActivated = false;
    boolean isExploding = false;
    private boolean hasExploded = false;
    private boolean hasLeftArea = false;
    private Animation animation;
    private final int ANIMATION_DURATION = 24;
    private final ExplosifInteractionHandler handler = new ExplosifInteractionHandler();
    private boolean immunity = true;
    private int immunityTimer = 8;


    public Explosif(Area area, DiscreteCoordinates coords) {
        super(area, Orientation.DOWN, coords);
        timer = 50;
        animation =  new Animation("icoop/explosive", 2, 1, 1, this , 16, 16,
                ANIMATION_DURATION/2, true);
    }

    public boolean immunity() { return immunity; }



    @Override
    public void update(float deltaTime) {
        if (immunity){
            immunityTimer--;
            if (immunityTimer <= 0){
                immunity = false;
            }
        }

        if (isActivated) {
            animation.update(deltaTime);
            if (!isExploding) {
                timer--;
                if (timer <= 0) {
                    explode();
                }
            }
            else {
                if (animation.isCompleted()){
                    hasExploded = true;
                }
            }
        }
    }


    public void activate() {isActivated = true;}


    public void explode() {
        isActivated = true;
        isExploding = true;
        animation = new Animation("icoop/explosion", 7, 1, 1, this , 32,
                32, ANIMATION_DURATION/7, false);
        }


    public boolean hasExploded() {return hasExploded;}


    public void enterArea(Area area, DiscreteCoordinates position) {
        area.registerActor(this);
        setOwnerArea(area);
        setCurrentPosition(position.toVector());
    }

    public void leaveArea() {
        if (!hasLeftArea) {
            if (getOwnerArea() != null) {
                getOwnerArea().unregisterActor(this); // Unregister the actor
                setOwnerArea(null); // Clear the reference to the owner area
            }
            hasLeftArea = true;
        }
    }

    public void draw(Canvas canvas) {animation.draw(canvas);}

    @Override
    public List<DiscreteCoordinates> getCurrentCells() {
        return Collections.singletonList(getCurrentMainCellCoordinates());
    }

    @Override
    public List<DiscreteCoordinates> getFieldOfViewCells() {
        List<DiscreteCoordinates> fieldOfView = new ArrayList<>();
        DiscreteCoordinates position = getCurrentMainCellCoordinates();

        // adds the 4 closest Cells
        fieldOfView.add(new DiscreteCoordinates(position.x + 1, position.y)); // Right
        fieldOfView.add(new DiscreteCoordinates(position.x - 1, position.y)); // Left
        fieldOfView.add(new DiscreteCoordinates(position.x, position.y + 1)); // Up
        fieldOfView.add(new DiscreteCoordinates(position.x, position.y - 1)); // Down

        return fieldOfView;
    }

    private class ExplosifInteractionHandler implements ICoopInteractionVisitor {

        @Override
        public void interactWith(Rocher other, boolean isCellInteraction){
            //Not sure if it HAS to be a Viewinteraction or CellInteraction also destroys the rock
            DiscreteCoordinates rock = other.getCurrentMainCellCoordinates();
            for (DiscreteCoordinates a : getFieldOfViewCells()){
                if (a.x == rock.x && a.y == rock.y){
                    other.destroy();
                }
            }
        }
        public void interactWith(ICoopPlayer other, boolean isCellInteraction){
            DiscreteCoordinates player = other.getCurrentMainCellCoordinates();
            for (DiscreteCoordinates a : getFieldOfViewCells()){
                if (a.x == player.x && a.y == player.y){
                    if (!isCellInteraction){
                        other.takeAHit(2, Damage.PHYSICAL);
                    }
                }
            }
        }
        @Override
        public void interactWith(Explosif other, boolean isCellInteraction) {
            DiscreteCoordinates bomb = other.getCurrentMainCellCoordinates();
            for (DiscreteCoordinates a : getFieldOfViewCells()) {
                if (a.x == bomb.x && a.y == bomb.y) {
                    other.activate();
                }
            }
        }
        @Override
        public void interactWith(ElementalWall other, boolean isCellInteraction ) {
            DiscreteCoordinates wall = other.getCurrentMainCellCoordinates();
            for (DiscreteCoordinates a : getFieldOfViewCells()){
                if (a.x == wall.x && a.y == wall.y){
                    other.destroy();
                }
            }
        }

    }

    @Override
    public boolean wantsCellInteraction() {
        return isExploding;
    }

    @Override
    public boolean wantsViewInteraction() {return isExploding;}

    @Override
    public void interactWith(Interactable other, boolean isCellInteraction) {
        other.acceptInteraction(handler, isCellInteraction);
    }

    @Override
    public boolean takeCellSpace() {
        if (!isActivated) return false;
        else return true;
    }

    @Override
    public boolean isCellInteractable() {
        return timer!=0 && !isActivated;
    }

    @Override
    public boolean isViewInteractable() {
        return timer!=0;
    }

    //Still not sure how this method should be. To Confirm.
    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        if (v==null);
        else {

            if ((!hasExploded) /*&& ( visitor.wantsViewInteraction())*/){
                ((ICoopInteractionVisitor) v).interactWith (this, isCellInteraction );
            }
            /*\else if ((!hasExploded)&&(!isActivated)&&(visitor.wantsCellInteraction())) {
                ((ICoopInteractionVisitor) v).interactWith (this, isCellInteraction );
            }*/
        }

    }

}
