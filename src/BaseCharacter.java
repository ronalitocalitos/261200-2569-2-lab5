public abstract class BaseCharacter implements Character {
    protected String name;
    protected double maxHp;
    protected double hp;
    protected double maxMana;
    protected double mana;
    protected double baseDamage;
    protected double speed;

    protected double attackBonus = 0;
    protected double speedBonus = 0;
    protected double weight = 0;
    protected boolean evadeMud = false;
    protected Accessory accessory = null;
    protected BaseCharacter(String name, double maxHp, double maxMana, double baseDamage, double speed) {
        this.name = name;
        this.maxHp = maxHp;
        this.hp = maxHp;
        this.maxMana = maxMana;
        this.mana = maxMana;
        this.baseDamage = baseDamage;
        this.speed = speed;
    }
    public String getName() { return name; }
    public double getMaxHp() { return maxHp; }
    public double getMaxMana() { return maxMana; }
    public double getSpeed() {
        double speed = this.speed + this.speedBonus - this.weight;
        return Math.max(speed, 0.0);
    }
    protected double getTotalDamage() {
        return baseDamage + attackBonus;
    }

    public void attack(Character target) {
        double dmg = getTotalDamage();
        IO.println(name + " attacks " + target.getName() + " for " + dmg + " dmg");
        target.takeDamage(dmg);
    }

    public void takeDamage(double dmg) {
        hp = Math.max(0, hp - dmg);
        IO.println(name + " HP: " + hp + "/" + maxHp);
    }

    public void equip(Accessory item) {
        accessory = item;
        item.applyStat(this);
    }

    public void unequip(Accessory item) {
        item.removeStat(this);
    }

    public void addAttackBonus(double amount) { this.attackBonus += amount; }
    public void addSpeedBonus(double amount) { this.speedBonus += amount; }
    public void addWeight(double amount) { this.weight += amount; }
    public void setEvadeMud(boolean canEvade) { this.evadeMud = canEvade; }

}
