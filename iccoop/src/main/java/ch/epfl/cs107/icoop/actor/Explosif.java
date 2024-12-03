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
import ch.epfl.cs107.play.window.Canvas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static ch.epfl.cs107.icoop.actor.ICoopPlayer.ANIMATION_DURATION;

public class Explosif extends AreaEntity implements Interactor {

    private int timer;
    private boolean isActivated = false;
    private boolean hasExploded;
    private Animation animation;
    private ExplosifInteractionHandler handler = new ExplosifInteractionHandler();
    private boolean hasLeftArea = false;

    public Explosif(Area area, Orientation orientation, DiscreteCoordinates coords, int timer) {
        super(area, orientation, coords);
        this.timer = timer;
        this.hasExploded = false;
        animation =  new Animation("icoop/explosive", 2, 1, 1, this , 16, 16,
                ANIMATION_DURATION/2, true);
    }
    @Override
    public void update(float deltaTime) {
        if (isActivated) {
            if (!hasExploded) {
                timer--;
                if (timer <= 0) {
                    explode();
                    // Trigger the explosion
                }
            } else {
                disappear(); // Handle disappearance after explosion
            }
        }
    }
    private void disappear() {
        isActivated = false; // Deactivate the object
        System.out.println("Object has disappeared.");
    }


    public void activate() {isActivated = true;}


    public void explode() {
        hasExploded = true;
        animation = new Animation("icoop/explosion", 7, 1, 1, this , 32,
                32, ANIMATION_DURATION/7, false);
    }


    public boolean hasExploded() { return hasExploded; }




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

    public void draw(Canvas canvas) {
        animation.draw(canvas);
    }

    @Override
    public List<DiscreteCoordinates> getCurrentCells() {
        return Collections.singletonList(getCurrentMainCellCoordinates());
    }

    @Override
    public List<DiscreteCoordinates> getFieldOfViewCells() {
        List<DiscreteCoordinates> fieldOfView = new ArrayList<>();
        DiscreteCoordinates position = getCurrentMainCellCoordinates();

        // ajoueter les 4 cells les plus proches
        fieldOfView.add(new DiscreteCoordinates(position.x + 1, position.y)); // Right
        fieldOfView.add(new DiscreteCoordinates(position.x - 1, position.y)); // Left
        fieldOfView.add(new DiscreteCoordinates(position.x, position.y + 1)); // Up
        fieldOfView.add(new DiscreteCoordinates(position.x, position.y - 1)); // Down

        return fieldOfView;
    }

    private class ExplosifInteractionHandler implements ICoopInteractionVisitor {
        public void interactWith(Rocher other, boolean isCellInteraction){
            System.out.println("interactWith(Rocher) called for " + other);
            if (isCellInteraction && other != null) {
                other.destroy();
                System.out.println("Rocher détruit à la position : " + other.getPosition()); // n est pas appele
            }
        }
    }

    @Override
    public boolean wantsCellInteraction() {
        return timer == 0;
    }

    @Override
    public boolean wantsViewInteraction() {
        return timer==0;
    }

    @Override
    public void interactWith(Interactable other, boolean isCellInteraction) {
        other.acceptInteraction(handler, isCellInteraction);
        System.out.println("testeé"); // si ca explose la fonction est biken appele

    }

    @Override
    public boolean takeCellSpace() {
        return false;
    }

    @Override
    public boolean isCellInteractable() {
        return timer!=0 && !isActivated;
    }

    @Override
    public boolean isViewInteractable() {
        return timer!=0;
    }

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
