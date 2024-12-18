package ch.epfl.cs107.icoop.handler;

import ch.epfl.cs107.icoop.actor.ICoopPlayer;
import ch.epfl.cs107.play.engine.actor.Graphics;
import ch.epfl.cs107.play.engine.actor.ImageGraphics;
import ch.epfl.cs107.play.io.ResourcePath;
import ch.epfl.cs107.play.math.RegionOfInterest;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.window.Canvas;

/**
 * A GUI that shows information about the player on the screen.
 */
public class ICoopPlayerStatusGUI implements Graphics {

    private final static int DEPTH = 2000;
    private final ICoopPlayer player;
    private final boolean flipped;

    /**
     * Constructor to initialize the GUI with a given player and orientation.
     *
     * @param player  the player whose status is to be displayed.
     * @param flipped indicates whether the display should be horizontally flipped.
     */
    public ICoopPlayerStatusGUI(ICoopPlayer player, boolean flipped) {
        this.player = player;
        this.flipped = flipped;
    }

    /**
     * Draws the player's status on the canvas.
     *
     * @param canvas the canvas on which to draw the player's status.
     */
    @Override
    public void draw(Canvas canvas) {
        // Compute width, height and anchor
        float width = canvas.getTransform().getX().getX();
        float height = canvas.getTransform().getY().getY();

        float ratio = canvas.getWidth() / (float) canvas.getHeight();
        if (ratio > 1)
            height = width / ratio;
        else
            width = height * ratio;

        Vector anchor = canvas.getTransform().getOrigin().sub(new Vector(flipped ? (-width / 2 + 2) : width / 2, height / 2));

        //Draw selected gear
        ImageGraphics gearDisplay = new ImageGraphics(ResourcePath.getSprite("icoop/gearDisplay"), 1.5f, 1.5f, new RegionOfInterest(0, 0, 32, 32), anchor.add(new Vector(0, height - 1.75f)), 1, DEPTH);
        ImageGraphics Item;
        if (player.getCurrentItem() == ICoopItem.WATER_ORB){
            Item = new ImageGraphics(ResourcePath.getSprite(player.getCurrentItem().getSpriteName()), 0.5f, 0.5f, new RegionOfInterest(0, 0, 32, 32),
                    anchor.add(new Vector(0.5f, height - 1.25f)), 1, DEPTH);
        }
        else if (player.getCurrentItem() == ICoopItem.FIRE_ORB){
            Item = new ImageGraphics(ResourcePath.getSprite(player.getCurrentItem().getSpriteName()), 0.5f, 0.5f, new RegionOfInterest(0, 64, 32, 32),
                    anchor.add(new Vector(0.5f, height - 1.25f)), 1, DEPTH);
        }
        else {
            Item = new ImageGraphics(ResourcePath.getSprite(player.getCurrentItem().getSpriteName()), 0.5f, 0.5f, new RegionOfInterest(0, 0, 16, 16),
                    anchor.add(new Vector(0.5f, height - 1.25f)), 1, DEPTH);
        }
        gearDisplay.draw(canvas);
        Item.draw(canvas);
    }
}
