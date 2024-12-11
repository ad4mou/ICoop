package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.Animation;
import ch.epfl.cs107.play.engine.actor.Entity;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.window.Canvas;

import java.util.List;

public class Fire extends Projectile{
    private static final int FIRE_DAMAGE = 1;
    private final Animation animation;
    private FireInteractionHandler handler = new FireInteractionHandler();

    public Fire(Area area, Orientation orientation, DiscreteCoordinates coords, int speed, int maxDistance) {
        super(area, orientation,coords, speed, maxDistance);
        animation = new Animation("icoop/fire", 7, 1, 1, this , 16, 16,
                        4, true);
    }

    public void update(float deltaTime){
        animation.update(deltaTime);
        super.update(deltaTime);
    }



    public void interactWith(Interactable other, boolean isCellInteraction){
        other.acceptInteraction(handler, isCellInteraction);
    }




    private class FireInteractionHandler implements ICoopInteractionVisitor {
        @Override
        public void interactWith(Foe other, boolean isCellInteraction){
            other.takeDamage(Damage.FIRE, FIRE_DAMAGE);
        }
        @Override
        public void interactWith(ICoopPlayer other, boolean isCellInteraction){
            other.takeAHit(FIRE_DAMAGE, Damage.FIRE);
        }
        @Override
        public void interactWith(Explosif other, boolean isCellInteraction){
            other.activate();
        }
    }


    public List<DiscreteCoordinates> getFieldOfViewCells() {
        return List.of(getCurrentMainCellCoordinates());
    }

    @Override
    public void draw(Canvas canvas) {
        animation.draw(canvas);
    }









}
