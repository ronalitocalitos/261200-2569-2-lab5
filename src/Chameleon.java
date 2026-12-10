public interface Chameleon extends Character {

    /**
     * Doubles this character's base damage at the cost of half their current HP.
     * effects: doubles this character's base damage and reduces current HP by half
     */
    void bloodBurn();

    /**
     * Attacks the specified target character with twice this character's base damage.
     * effects: reduces target's HP by twice this character's base damage (minimum 0)
     *
     * @param target the character to attack (must not be null)
     */
    void quickFire(Character target);
}