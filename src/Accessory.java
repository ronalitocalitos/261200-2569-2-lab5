public interface Accessory {
    String getName();
    double getWeight();
    void applyStat(Character owner);
    void removeStat(Character owner);
}
