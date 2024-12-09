package ch.epfl.cs107.icoop.actor;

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

import java.util.List;

public class HellSkull extends Foe{
    private static final float MIN_FLAME_INTERVAL = 0.5f;
    private static final float MAX_FLAME_INTERVAL = 2.0f;
    private static final int ANIMATION_DURATION = 12;
    private final HellSkullInteractionHandler handler = new HellSkullInteractionHandler();


    private float flameTimer;

    public HellSkull(Area owner, Orientation orientation, DiscreteCoordinates coordinates) {
        super(owner, orientation, coordinates, 1, List.of(Damage.PHYSICAL, Damage.WATER));
        regenerateFlameTimer();
    }

    private void regenerateFlameTimer() {
        flameTimer = RandomGenerator.getInstance().nextFloat(MIN_FLAME_INTERVAL, MAX_FLAME_INTERVAL);
    }

    private void shootFlame() {
        DiscreteCoordinates targetPosition = getCurrentMainCellCoordinates().jump(getOrientation().toVector());
        if (getOwnerArea().canEnterAreaCells(this, List.of(targetPosition))) {
            Fire fire = new Fire(getOwnerArea(), getOrientation(), targetPosition, 1, 5);
            getOwnerArea().registerActor(fire);
        }
    }


    @Override
    public void update(float deltaTime) {
        flameTimer -= deltaTime;
        if (flameTimer <= 0) {
            shootFlame();
            regenerateFlameTimer();
        }

        super.update(deltaTime);
    }

    @Override
    public void draw(Canvas canvas) {
        Orientation[] orders = new Orientation []{ Orientation.UP,
                Orientation.LEFT , Orientation.DOWN , Orientation.RIGHT};
        new OrientedAnimation("icoop/flameskull",
                ANIMATION_DURATION/3, this ,
                new Vector(-0.5f, -0.5f), orders ,
                3, 2, 2, 32, 32, true);
        super.draw(canvas);
    }

    @Override
    public List<DiscreteCoordinates> getCurrentCells() {
        return List.of(getCurrentMainCellCoordinates());
    }

    @Override
    public boolean takeCellSpace() {
        return false;
    }

    @Override
    public boolean isCellInteractable() {
        return true;
    }

    @Override
    public boolean isViewInteractable() {
        return false;
    }

    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
    }

    public void interactWith(Interactable other, boolean isCellInteraction) {
        other.acceptInteraction(handler, isCellInteraction);
    }


    private class HellSkullInteractionHandler implements ICoopInteractionVisitor {

        @Override
        public void interactWith(ICoopPlayer other, boolean isCellInteraction) {
            DiscreteCoordinates player = other.getCurrentMainCellCoordinates();
            for (DiscreteCoordinates a : getCurrentCells()) {
                if (a.x == player.x && a.y == player.y) {
                    if (!isCellInteraction) {
                        other.takeAHit(1, Damage.FIRE);
                    }
                }
            }
        }
    }

    public void enterArea(Area area, DiscreteCoordinates position) {
        area.registerActor(this);
        setOwnerArea(area);
        setCurrentPosition(position.toVector());
    }

}
