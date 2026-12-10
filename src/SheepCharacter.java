public class SheepCharacter extends BaseCharacter implements Sheep {
    /**
     * Constructs a new SheepCharacter with the specified name and default base stats
     *
     * @param name the name of this character (must not be null)
     */
    public SheepCharacter(String name) {
        super(name, 150, 120, 15, 12);
    }
    /**
     * {@inheritDoc}
     * effects: prints heals! and current Hp / max Hp to standard output
     */
    public void heal() {
        hp = Math.min(maxHp, hp + maxHp * 0.3);
        IO.println(name + " heals! HP -> " + hp + "/" + maxHp);
    }
    /**
     * {@inheritDoc}
     * effects: prints uses cAttack and max mana to standard output
     */
    public void cAttack(Character target) {
        IO.println(name + " uses cAttack (Max Mana: " + maxMana + ")");
        target.takeDamage(maxMana);
    }
}