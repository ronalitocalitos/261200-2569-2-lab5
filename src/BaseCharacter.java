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
    /**
     * Constructs a new BaseCharacter with the specified name and base attributes.
     * Current HP and mana are initialized to their respective maximum values.
     *
     * @param name       the name of this character (must not be null)
     * @param maxHp      the maximum HP of this character (must be > 0)
     * @param maxMana    the maximum mana of this character (must be >= 0)
     * @param baseDamage the base attack damage of this character (must be >= 0)
     * @param speed      the base movement/action speed of this character (must be >= 0)
     */
    protected BaseCharacter(String name, double maxHp, double maxMana, double baseDamage, double speed) {
        this.name = name;
        this.maxHp = maxHp;
        this.hp = maxHp;
        this.maxMana = maxMana;
        this.mana = maxMana;
        this.baseDamage = baseDamage;
        this.speed = speed;
    }
    /** {@inheritDoc} */
    public String getName() { return name; }
    /** {@inheritDoc} */
    public double getMaxHp() { return maxHp; }
    /** {@inheritDoc} */
    public double getMaxMana() { return maxMana; }
    /** {@inheritDoc} */
    public double getSpeed() {
        double speed = this.speed + this.speedBonus - this.weight;
        return Math.max(speed, 0.0);
    }
    /**
     * Returns the sum of base damage and bonus damage from accessory
     * @return the sum of base damage and bonus damage from accessory
     */
    protected double getTotalDamage() {
        return baseDamage + attackBonus;
    }
    /**
     * {@inheritDoc}
     * effects: prints the attack message to standard output
     */
    public void attack(Character target) {
        double dmg = getTotalDamage();
        IO.println(name + " attacks " + target.getName() + " for " + dmg + " dmg");
        target.takeDamage(dmg);
    }
    /**
     * {@inheritDoc}
     * effects: prints the updated HP status of this character to standard output
     */
    public void takeDamage(double dmg) {
        hp = Math.max(0, hp - dmg);
        IO.println(name + " HP: " + hp + "/" + maxHp);
    }
    /** {@inheritDoc} */
    public void equip(Accessory item) {
        accessory = item;
        item.applyStat(this);
    }
    /** {@inheritDoc} */
    public void unequip(Accessory item) {
        item.removeStat(this);
    }
    /**
     * Add a amount of bonus attack to attack bonus of character
     * effects:Add a amount of bonus attack to attack bonus of character
     * @param amount the attack bonus value to add
     */
    public void addAttackBonus(double amount) { this.attackBonus += amount; }
    /**
     * Add a amount of bonus speed to speed bonus of character
     * effects:Add a amount of bonus speed to speed bonus of character
     * @param amount the speed bonus value to add
     */
    public void addSpeedBonus(double amount) { this.speedBonus += amount; }
    /**
     * Add a amount weight to weight of character
     * effects:Add a amount of weight to weight of character
     * @param amount the weight value to add
     */
    public void addWeight(double amount) { this.weight += amount; }
    /**
     * set that you can surpass mud or no
     * effects:set that you can surpass mud or no
     * @param canEvade true if this character can evade mud, false otherwise
     */
    public void setEvadeMud(boolean canEvade) { this.evadeMud = canEvade; }

}
