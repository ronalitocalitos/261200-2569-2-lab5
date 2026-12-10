public abstract class BaseAccessory implements Accessory {
    protected String name;
    protected double weight;

    /**
     * Constructs a new BaseAccessory with the specified name and weight.
     *
     * @param name   the name of this accessory (must not be null)
     * @param weight the weight of this accessory (must be >= 0)
     */
    protected BaseAccessory(String name, double weight) {
        this.name = name;
        this.weight = weight;
    }

    /** {@inheritDoc} */
    public String getName() { return name; }

    /** {@inheritDoc} */
    public double getWeight() { return weight; }

    /** {@inheritDoc} */
    public void applyStat(Character owner) {
        if (owner instanceof BaseCharacter c) {
            c.addWeight(weight);
        }
    }
    /** {@inheritDoc} */
    public void removeStat(Character owner) {
        if (owner instanceof BaseCharacter c) {
            c.addWeight(-weight);
        }
    }
}