package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.actor.AreaEntity;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.RPGSprite;
import ch.epfl.cs107.play.engine.actor.Sprite;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.signal.logic.Logic;
import ch.epfl.cs107.play.window.Canvas;

import java.util.Collections;
import java.util.List;

/*
 *	Author:      Adam
 */
public class PressurePlate extends AreaEntity implements Logic {
    private boolean pressed = false;
    private Sprite[] plateSprites;

    public PressurePlate(Area a, DiscreteCoordinates position) {
        super(a, Orientation.DOWN, position);
        plateSprites = RPGSprite.extractSprites ("GroundPlateOff", 1, 1, 1, this,
                Vector.ZERO, 256, 256);

    }
    @Override
    public boolean isOn(){return pressed;}


    @Override
    public boolean isOff(){return !pressed;}

    public void activate(){pressed = true;}

    @Override
    public void draw(Canvas canvas) {
        plateSprites[0].draw(canvas);
    }

    public void update(float deltaTime){
        if (pressed) {
            pressed = false;
        }
    }

    public void enterArea(Area area, DiscreteCoordinates position) {
        area.registerActor(this);
        setOwnerArea(area);
        setCurrentPosition(position.toVector());
    }

    public List<DiscreteCoordinates> getCurrentCells() {
        return Collections.singletonList(getCurrentMainCellCoordinates());
    }

    @Override
    public boolean takeCellSpace(){ return false;}
    @Override
    public boolean isCellInteractable() { return true;}
    @Override
    public boolean isViewInteractable() { return false;}
    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction){
        if (v==null);
        else ((ICoopInteractionVisitor) v).interactWith (this, isCellInteraction );
    }








}
