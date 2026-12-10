public interface Sheep extends Character {

    /**
     * Restores 30% of this character's maximum HP (capped at maximum HP).
     * effects: increases this character's current HP by 30% of maximum HP, up to maximum HP
     */
    void heal();

    /**
     * Attacks the specified target character with damage equal to this character's max mana.
     * effects: reduces target's HP by this character's max mana (minimum 0)
     *
     * @param target the character to attack (must not be null)
     */
    void cAttack(Character target);
}