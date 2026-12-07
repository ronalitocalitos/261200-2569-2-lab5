public class MudBoot extends BaseAccessory implements Boot {
    private final double speedBonus;
    private final boolean evadeMud;

    public MudBoot(String name, double weight, double speedBonus, boolean evadeMud) {
        super(name, weight);
        this.speedBonus = speedBonus;
        this.evadeMud = evadeMud;
    }
    public double getSpeedBonus() { return speedBonus; }
    public boolean canEvadeMud() { return evadeMud; }

    public void applyStat(Character owner) {
        super.applyStat(owner);
        if (owner instanceof BaseCharacter c) {
            c.addSpeedBonus(speedBonus);
            if (evadeMud) c.setEvadeMud(true);
        }
    }

    public void removeStat(Character owner) {
        super.removeStat(owner);
        if (owner instanceof BaseCharacter c) {
            c.addSpeedBonus(-speedBonus);
            if (evadeMud) c.setEvadeMud(false);
        }
    }
}