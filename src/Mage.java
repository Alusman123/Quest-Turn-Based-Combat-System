
import java.util.Random;

public class Mage extends Hero {

    static Random random = new Random();

    public Mage(String name) {
        super(name, "Mage", 95, 100, 20, 3);
    }

    @Override
    void attack(Character target) {
        System.out.println("\nMage casts an arcane bolt!");
        target.takeDamage(getAttack() + random.nextInt(8));
    }

    @Override
    void specialAttack(Character target) {
        if (useMP(18)) {
            System.out.println("\nARCANE NOVA!");
            target.takeDamage(getAttack() + 35);
        }
    }
}
