package ch.epfl.cs107.icoop.actor;

/*
 *	Author:      Adam
 */
public enum Damage {
    WATER, FIRE, PHYSICAL,ALL;

    /**
     * Checks if the current damage type is equal to the specified damage type.
     *
     * @param damage the damage type to compare with
     * @return true if the damage types are the same, false otherwise
     */
    public boolean equals(Damage damage) {
        return this == damage;
    }






}




