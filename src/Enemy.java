
import java.util.Random;

public class Enemy extends Character {

    static Random random = new Random();

    public Enemy(String name, int hp, int attack, int defense) {
        super(name, hp, attack, defense);
    }

    @Override
    void attack(Character target) {
        System.out.println("\n" + getName() +
                " attacks " + target.getName() + "!");

        int damage = getAttack() + random.nextInt(7);
        target.takeDamage(damage);
    }
}
