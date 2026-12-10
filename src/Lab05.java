public class Lab05 {
    public static void main(String[] args) {
        /**
         * Runs a demonstration testing character attributes, accessory equipping/unequipping,
         * skills, and combat interactions.
         * effects: prints the test outputs and combat logs to standard output
         *
         * @param args command-line arguments (not used)
         */
        Bryson bryson = new BrysonCharacter("Bryson");
        Sheep sheep = new SheepCharacter("Sheep");
        Chameleon chameleon = new ChameleonCharacter("Chameleon");

        Bangle bangle = new SpikeBangle("Ruby Bangle", 2.0, 15.0);
        Boot boot = new MudBoot("Swamp Boot", 1.5, 8.0, true);

        IO.println("=== Accessories ===");
        IO.println("Name: " + bangle.getName() + " | Atk Bonus: " + bangle.getAttackBonus());
        IO.println("Name: " + boot.getName() + " | Speed Bonus: " + boot.getSpeedBonus() + " | Can Evade Mud?: " + boot.canEvadeMud());

        IO.println("\n=== Equip Test ===");
        IO.println("Sheep speed before boot: " + sheep.getSpeed());
        sheep.equip(boot);
        IO.println("Sheep speed after boot: " + sheep.getSpeed());

        bryson.equip(bangle);
        bryson.attack(sheep);

        IO.println("\n=== Skills & Combat ===");
        IO.println("Bryson MaxHP before Titan Form: " + bryson.getMaxHp());
        bryson.titanForm();
        IO.println("Bryson MaxHP after Titan Form: " + bryson.getMaxHp());

        bryson.berserkerRush();
        bryson.attack(sheep);

        sheep.heal();
        sheep.cAttack(bryson);

        chameleon.bloodBurn();
        chameleon.quickFire(sheep);

        IO.println("\n=== Unequip Test ===");
        sheep.unequip(boot);
        IO.println("Sheep speed after unequip boot: " + sheep.getSpeed());

        bryson.unequip(bangle);
        bryson.attack(chameleon);
    }
}