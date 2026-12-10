public interface Boot extends Accessory{
    /**
     * return this boot speed bonus
     * @return this boot speed bonus
     */
    double getSpeedBonus();

    /**
     * return true if this boot can evade mud false otherwise
     * @return true if this boot can evade mud false otherwise
     */
    boolean canEvadeMud();
}
