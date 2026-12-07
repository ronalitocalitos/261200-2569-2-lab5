public class ChameleonCharacter extends BaseCharacter implements Chameleon {
    public ChameleonCharacter(String name){
        super(name,70,50,20,20);
    }
    public void bloodBurn(){
        this.hp /= 2.0;
        IO.println(name + " uses Blood Burn! HP -> " + hp);
    }
    public void quickFire(Character target){
        IO.println(name + " uses Quick Fire!");
        target.takeDamage(baseDamage*2);
    }
}
