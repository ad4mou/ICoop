package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.Animation;
import ch.epfl.cs107.play.engine.actor.Entity;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;

import java.util.List;

public class Fire extends Projectile implements Unstoppable{
    private static final int FIRE_DAMAGE = 1;

    public Fire(Area area, Orientation orientation, DiscreteCoordinates coords, int speed, int maxDistance) {
        super(area, orientation,coords, speed, maxDistance);
    }

    @Override
    protected void interactWith(Entity entity) {
        if (entity instanceof Foe) {
            Foe foe = (Foe) entity;
            foe.takeDamage(Damage.FIRE, FIRE_DAMAGE);
        } else if (entity instanceof ICoopPlayer) {
            ICoopPlayer player = (ICoopPlayer) entity;
            player.takeAHit(FIRE_DAMAGE, Damage.FIRE);
        }else if (entity instanceof Explosif) {
            Explosif explosive = (Explosif) entity;
            explosive.explode();
        }
    }

    @Override
    protected void disappear() {
        super.disappear();
        new Animation("icoop/fire", 7, 1, 1, this , 16, 16, 4, true);
    }

    @Override
    public List<DiscreteCoordinates> getCurrentCells() {
        return List.of();
    }

    @Override
    public boolean takeCellSpace() {
        return false;
    }

    @Override
    public boolean isCellInteractable() {
        return false;
    }

    @Override
    public boolean isViewInteractable() {
        return false;
    }

    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {

    }
}
