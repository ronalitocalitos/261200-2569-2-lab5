public abstract class BaseAccessory implements Accessory {
    protected String name;
    protected double weight;

    protected BaseAccessory(String name, double weight) {
        this.name = name;
        this.weight = weight;
    }
    public String getName() { return name; }
    public double getWeight() { return weight; }

    public void applyStat(Character owner) {
        if (owner instanceof BaseCharacter c) {
            c.addWeight(weight);
        }
    }

    public void removeStat(Character owner) {
        if (owner instanceof BaseCharacter c) {
            c.addWeight(-weight);
        }
    }
}
