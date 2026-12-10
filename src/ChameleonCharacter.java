public class ChameleonCharacter extends BaseCharacter implements Chameleon {
    /**
     * Constructs a new ChameleonCharacter with the specified name and default base stats
     *
     * @param name the name of this character (must not be null)
     */
    public ChameleonCharacter(String name){
        super(name,70,50,20,20);
    }
    /**
     * {@inheritDoc}
     * effects: prints uses Blood Burn! and current Hp to standard output
     */
    public void bloodBurn(){
        this.hp /= 2.0;
        this.baseDamage *= 2;
        IO.println(name + " uses Blood Burn! HP -> " + hp);
    }
    /**
     * {@inheritDoc}
     * effects: prints uses Quick Fire! to standard output
     */
    public void quickFire(Character target){
        IO.println(name + " uses Quick Fire!");
        target.takeDamage(baseDamage*2);
    }
}
