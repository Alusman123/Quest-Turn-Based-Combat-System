
import java.util.Random;

public class Archer extends Hero {

    static Random random = new Random();

    public Archer(String name) {
        super(name, "Archer", 110, 70, 24, 5);
    }

    @Override
    void attack(Character target) {
        System.out.println("\nArcher shoots an arrow!");
        target.takeDamage(getAttack() + random.nextInt(8));
    }

    @Override
    void specialAttack(Character target) {
        if (useMP(18)) {
            System.out.println("\nSTARFALL VOLLEY!");
            target.takeDamage(getAttack() + 28);
        }
    }
}
