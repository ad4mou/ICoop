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

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static ch.epfl.cs107.icoop.actor.ICoopPlayer.ANIMATION_DURATION;
// j ai avance  masi quelque soucis : je n arirve pas a faire les exploisioisn mais sinon la redefiniton des fonctions devrai etre bonnes. DOnc si tu peux voir les ofrnctiosn sur les explsoiions.
public class Explosif extends AreaEntity implements Interactor {

    private int timer;
    private boolean isActivated = false;
    private boolean hasExploded;

    public Explosif(Area area, Orientation orientation, DiscreteCoordinates coords, int timer) {
        super(area, orientation, coords);
        this.timer = timer;
        this.hasExploded = false;
    }
    @Override
    public void update(float deltaTime) {
        if (isActivated && !hasExploded) {
            timer--;
            if (timer <= 0) {
                explode();
                hasExploded = true;
            }
        }
    }

    private void explode() {
        hasExploded = true;
        playExplosionAnimation();
        destroyAdjacentRocks();
        disappear();
    }

    private void destroyAdjacentRocks() {
        // Obtenir les cellules adjacentes
        List<DiscreteCoordinates> adjacentCells = getFieldOfViewCells();

        // Parcourir chaque cellule adjacente
        for (DiscreteCoordinates cell : adjacentCells) {
            // Vérifier si un obstacle existe sur cette cellule
            Obstacle obstacle = getObstacleAt(cell);

            // Si un obstacle destructible est trouvé, le détruire
            if (obstacle != null && obstacle.destructible) {
                obstacle.destroy();
            }
        }
    }
    private void playExplosionAnimation() {
        if (!hasExploded) {
            new Animation("icoop/explosive", 2, 1, 1, this , 16, 16,
                    ANIMATION_DURATION/2, true);
        }
        else new Animation("icoop/explosion", 7, 1, 1, this , 32, 32,
                ANIMATION_DURATION/7, false);
    }

    @Override
    public List<DiscreteCoordinates> getCurrentCells() {
        return Collections.singletonList(getCurrentMainCellCoordinates());
    }

    @Override
    public List<DiscreteCoordinates> getFieldOfViewCells() {
        List<DiscreteCoordinates> fieldOfView = new ArrayList<>();
        DiscreteCoordinates position = getCurrentMainCellCoordinates();

        // add the 4 cells close by (up, down, left and right)
        fieldOfView.add(new DiscreteCoordinates(position.x + 1, position.y)); // Right
        fieldOfView.add(new DiscreteCoordinates(position.x - 1, position.y)); // Left
        fieldOfView.add(new DiscreteCoordinates(position.x, position.y + 1)); // Up
        fieldOfView.add(new DiscreteCoordinates(position.x, position.y - 1)); // Down

        return fieldOfView;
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
            Interactor visitor = (Interactor) v;
            if ((!hasExploded) && ( visitor.wantsViewInteraction())){
                ((ICoopInteractionVisitor) v).interactWith (this, isCellInteraction );
            }
            else if ((!hasExploded)&&(!isActivated)&&(visitor.wantsCellInteraction())) {
                ((ICoopInteractionVisitor) v).interactWith (this, isCellInteraction );
            }
        }

    }
}
