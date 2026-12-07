public interface Character {
    String getName();
    double getMaxHp();
    double getMaxMana();
    double getSpeed();
    void attack(Character target);
    void takeDamage(double amount);
    void equip(Accessory item);
    void unequip(Accessory item);
}
