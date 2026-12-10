public interface Character {

    /**
     * Returns the name of this character.
     *
     * @return the name of this character
     */
    String getName();

    /**
     * Returns the maximum HP of this character.
     *
     * @return the maximum HP of this character
     */
    double getMaxHp();

    /**
     * Returns the maximum mana of this character.
     *
     * @return the maximum mana of this character
     */
    double getMaxMana();

    /**
     * Returns the speed of this character.
     *
     * @return the speed of this character
     */
    double getSpeed();

    /**
     * Attacks the specified target character.
     * effects: reduces target's HP by this character's attack damage (minimum 0)
     *
     * @param target the character to attack (must not be null)
     */
    void attack(Character target);

    /**
     * Do damage on this character.
     * effects: reduces this character's HP by amount (minimum 0)
     *
     * @param amount the amount of damage taken
     */
    void takeDamage(double amount);

    /**
     * Equips an accessory to this character.
     * effects: adds item to this character's equipped accessories and applies its stat bonuses
     *
     * @param item the accessory to equip (must not be null)
     */
    void equip(Accessory item);

    /**
     * Unequips an accessory from this character.
     * effects: removes item from this character's equipped accessories and removes its stat bonuses
     *
     * @param item the accessory to unequip (must not be null and must be currently equipped)
     */
    void unequip(Accessory item);
}