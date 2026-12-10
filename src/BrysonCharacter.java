public class BrysonCharacter extends BaseCharacter implements Bryson{
    /**
     * Constructs a new BrysonCharacter with the specified name and default base stats
     *
     * @param name the name of this character (must not be null)
     */
    public BrysonCharacter(String name) {
        super(name, 200, 50, 25, 10);
    }
    /**
     * {@inheritDoc}
     * effects: prints uses Berserker! Rush and current Base damage to standard output
     */
    public void berserkerRush() {
        baseDamage *= 2;
        IO.println(name + " uses Berserker Rush! Base DMG -> " + baseDamage);
    }
    /**
     * {@inheritDoc}
     * effects: prints uses Titan Form! and current max hp to standard output
     */
    public void titanForm() {
        maxHp *= 2;
        hp = maxHp;
        IO.println(name + " uses Titan Form! MaxHP -> " + maxHp);
    }
}
