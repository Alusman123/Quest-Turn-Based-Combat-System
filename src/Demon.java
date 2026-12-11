
import java.util.Random;

public class Demon extends Hero {

    static Random random = new Random();

    public Demon(String name) {
        super(name, "Demon", 120, 60, 31, 5);
    }

    @Override
    void attack(Character target) {
        System.out.println("\nDemon attacks with fiery claws!");
        target.takeDamage(getAttack() + random.nextInt(8));
    }

    @Override
    void specialAttack(Character target) {
        if (useMP(12)) {
            System.out.println("\nINFERNAL RAVAGER!");
            target.takeDamage(getAttack() + 32);
        }
    }
}
