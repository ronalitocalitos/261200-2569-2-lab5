public class BrysonCharacter extends BaseCharacter implements Bryson{
    public BrysonCharacter(String name) {
        super(name, 200, 50, 25, 10);
    }

    public void berserkerRush() {
        baseDamage *= 2;
        IO.println(name + " uses Berserker Rush! Base DMG -> " + baseDamage);
    }

    public void titanForm() {
        maxHp *= 2;
        hp = maxHp;
        IO.println(name + " uses Titan Form! MaxHP -> " + maxHp);
    }
}
