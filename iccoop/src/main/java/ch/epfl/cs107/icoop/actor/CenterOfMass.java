package ch.epfl.cs107.icoop.actor;

import ch.epfl.cs107.play.engine.actor.Actor;
import ch.epfl.cs107.play.math.Transform;
import ch.epfl.cs107.play.math.Vector;

public class CenterOfMass implements Actor {

    private final Actor[] actors;

    /**
     * Constructs a new CenterOfMass object with the provided actors.
     * The center of mass will be calculated based on the positions and velocities of the given actors.
     *
     * @param actor The first actor
     * @param restOfActors Additional actors that contribute to the center of mass
     */
    public CenterOfMass(Actor actor, Actor... restOfActors) {
        this.actors = new Actor[restOfActors.length + 1];
        actors[0] = actor;
        System.arraycopy(restOfActors, 0, this.actors, 1, restOfActors.length);
    }

    /**
     * Returns the average position of all the actors contributing to the center of mass.
     * The position is the sum of all actors' positions divided by the number of actors.
     *
     * @return The calculated center of mass position
     */
    @Override
    public Vector getPosition() {
        Vector position = Vector.ZERO;
        for (Actor actor : actors) {
            position = position.add(actor.getPosition());
        }
        return position.mul(1f / actors.length);
    }

    /**
     * Returns a transformation that represents the center of mass,
     * which is a translation based on the center of mass position.
     *
     * @return The transformation of the center of mass
     */
    @Override
    public Transform getTransform() {
        return Transform.I.translated(getPosition());
    }

    /**
     * Returns the average velocity of all the actors contributing to the center of mass.
     * The velocity is the sum of all actors' velocities divided by the number of actors.
     *
     * @return The calculated center of mass velocity
     */
    @Override
    public Vector getVelocity() {
        Vector velocity = Vector.ZERO;
        for (Actor actor : actors) {
            velocity = velocity.add(actor.getVelocity());
        }
        return velocity.mul(1f / actors.length);
    }
}
