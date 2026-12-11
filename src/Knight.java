
import java.util.Random;

public class Knight extends Hero {

    static Random random = new Random();

    public Knight(String name) {
        super(name, "Knight", 140, 45, 19, 8);
    }

    @Override
    void attack(Character target) {
        System.out.println("\nKnight performs a sword strike!");
        target.takeDamage(getAttack() + random.nextInt(8));
    }

    @Override
    void specialAttack(Character target) {
        if (useMP(12)) {
            System.out.println("\nCRIMSON BREAKER!");
            target.takeDamage(getAttack() + 30);
        }
    }
}
