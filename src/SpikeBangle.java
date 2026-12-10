public class SpikeBangle extends BaseAccessory implements Bangle {
    private final double attackBonus;

    /**
     * Constructs a new SpikeBangle with the specified name, weight, and attack bonus.
     *
     * @param name        the name of this spike bangle (must not be null)
     * @param weight      the weight of this spike bangle (must be >= 0)
     * @param attackBonus the attack bonus provided by this spike bangle (must be >= 0)
     */
    public SpikeBangle(String name, double weight, double attackBonus) {
        super(name, weight);
        this.attackBonus = attackBonus;
    }

    /** {@inheritDoc} */
    public double getAttackBonus() { return attackBonus; }

    /**
     * {@inheritDoc}
     * effects: adds this bangle's attack bonus to owner if owner is a BaseCharacter
     */
    public void applyStat(Character owner) {
        super.applyStat(owner);
        if (owner instanceof BaseCharacter c) {
            c.addAttackBonus(attackBonus);
        }
    }

    /**
     * {@inheritDoc}
     * effects: removes this bangle's attack bonus from owner if owner is a BaseCharacter
     */
    public void removeStat(Character owner) {
        super.removeStat(owner);
        if (owner instanceof BaseCharacter c) {
            c.addAttackBonus(-attackBonus);
        }
    }
}