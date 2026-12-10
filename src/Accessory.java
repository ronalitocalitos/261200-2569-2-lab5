public interface Accessory {

    /**
     * Returns the name of this accessory.
     *
     * @return the name of this accessory
     */
    String getName();

    /**
     * Returns the weight of this accessory.
     *
     * @return the weight of this accessory
     */
    double getWeight();

    /**
     * Applies this accessory's weight and stat bonuses to the specified owner.
     * effects: adds this accessory's weight and stat bonuses to owner
     *
     * @param owner the character equipping this accessory (must not be null)
     */
    void applyStat(Character owner);

    /**
     * Removes this accessory's weight and stat bonuses from the specified owner.
     * effects: removes this accessory's weight and stat bonuses from owner
     *
     * @param owner the character unequipping this accessory (must not be null)
     */
    void removeStat(Character owner);
}