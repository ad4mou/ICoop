package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.engine.actor.Animation;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.window.Canvas;

import java.util.List;

public class Ball extends Projectile implements ElementalEntity{
    private static final int WATER_DAMAGE = 1;
    private static final int FIRE_DAMAGE = 1;
    private Animation animation;
    private BallInteractionHandler handler = new BallInteractionHandler();
    private boolean element;
    private String name;
    private final static int ANIMATION_DURATION = 12;

    public Ball(Area area, Orientation orientation, DiscreteCoordinates coords, int speed, boolean element) {
        super(area, orientation,coords, speed, 100);
        this.element = element;
        if (element) {
            name = "icoop/magicWaterProjectile";
            }
        else {
            name = "icoop/magicFireProjectile"; }
        animation = new Animation(name, 4, 1, 1, this , 32, 32,
                ANIMATION_DURATION/4, true);
    }

    public boolean element(){ return element; }

    public void update(float deltaTime){
        animation.update(deltaTime);
        super.update(deltaTime);
    }



    public void interactWith(Interactable other, boolean isCellInteraction){
        other.acceptInteraction(handler, isCellInteraction);
    }




    private class BallInteractionHandler implements ICoopInteractionVisitor {
        @Override
        public void interactWith(Foe other, boolean isCellInteraction){
            if (other.isAlive()){
                if (element) {
                    other.takeDamage(Damage.WATER, WATER_DAMAGE);
                }else other.takeDamage(Damage.FIRE, FIRE_DAMAGE);
                leaveArea();
            }

        }

        @Override
        public void interactWith(Explosif other, boolean isCellInteraction){
            other.explode();
            leaveArea();
        }

        @Override
        public void interactWith(Rocher other, boolean isCellInteraction) {
            other.destroy();
            leaveArea();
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
