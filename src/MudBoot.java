public class MudBoot extends BaseAccessory implements Boot {
    private final double speedBonus;
    private final boolean evadeMud;

    /**
     * Constructs a new MudBoot with the specified name, weight, speed bonus, and mud-evasion capability.
     *
     * @param name       the name of this mud boot (must not be null)
     * @param weight     the weight of this mud boot (must be >= 0)
     * @param speedBonus the speed bonus provided by this mud boot (must be >= 0)
     * @param evadeMud   true if this mud boot can evade mud, false otherwise
     */
    public MudBoot(String name, double weight, double speedBonus, boolean evadeMud) {
        super(name, weight);
        this.speedBonus = speedBonus;
        this.evadeMud = evadeMud;
    }

    /** {@inheritDoc} */
    public double getSpeedBonus() { return speedBonus; }

    /** {@inheritDoc} */
    public boolean canEvadeMud() { return evadeMud; }

    /**
     * {@inheritDoc}
     * effects: adds this boot's speed bonus and sets mud-evasion to true on owner if owner is a BaseCharacter and evadeMud is true
     */
    public void applyStat(Character owner) {
        super.applyStat(owner);
        if (owner instanceof BaseCharacter c) {
            c.addSpeedBonus(speedBonus);
            if (evadeMud) c.setEvadeMud(true);
        }
    }

    /**
     * {@inheritDoc}
     * effects: removes this boot's speed bonus and sets mud-evasion to false on owner if owner is a BaseCharacter and evadeMud is true
     */
    public void removeStat(Character owner) {
        super.removeStat(owner);
        if (owner instanceof BaseCharacter c) {
            c.addSpeedBonus(-speedBonus);
            if (evadeMud) c.setEvadeMud(false);
        }
    }
}