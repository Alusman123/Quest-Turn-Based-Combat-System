
import java.util.Random;

public class Angel extends Hero {

    static Random random = new Random();

    public Angel(String name) {
        super(name, "Angel", 125, 85, 30, 7);
    }

    @Override
    void attack(Character target) {
        System.out.println("\nAngel strikes with holy light!");
        target.takeDamage(getAttack() + random.nextInt(8));
    }

    @Override
    void specialAttack(Character target) {
        if (useMP(18)) {
            System.out.println("\nCELESTIAL JUDGMENT!");
            target.takeDamage(getAttack() + 25);
            heal(20);
            System.out.println("Angel recovers 20 HP!");
        }
    }
}

