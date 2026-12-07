public class SpikeBangle extends BaseAccessory implements Bangle{
    private final double attackBonus;

    public SpikeBangle(String name, double weight, double attackBonus) {
        super(name, weight);
        this.attackBonus = attackBonus;
    }

    public double getAttackBonus() { return attackBonus; }


    public void applyStat(Character owner) {
        super.applyStat(owner); // เพิ่ม weight จากคลาสแม่
        if (owner instanceof BaseCharacter c) {
            c.addAttackBonus(attackBonus);
        }
    }

    public void removeStat(Character owner) {
        super.removeStat(owner);
        if (owner instanceof BaseCharacter c) {
            c.addAttackBonus(-attackBonus);
        }
    }
}
