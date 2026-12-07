public class SheepCharacter extends BaseCharacter implements Sheep {
    public SheepCharacter(String name) {
        super(name, 150, 120, 15, 12);
    }

    public void heal() {
        hp = Math.min(maxHp, hp + maxHp * 0.3);
        IO.println(name + " heals! HP -> " + hp + "/" + maxHp);
    }

    public void cAttack(Character target) {
        IO.println(name + " uses cAttack (Max Mana: " + maxMana + ")");
        target.takeDamage(maxMana);
    }
}