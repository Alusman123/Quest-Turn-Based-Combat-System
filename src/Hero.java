
public abstract class Hero extends Character {

    private String type;
    private int mp;
    private int potions = 3;

    public Hero(String name, String type, int hp,
                int mp, int attack, int defense) {

        super(name, hp, attack, defense);
        this.type = type;
        this.mp = mp;
    }

    public String getType() {
        return type;
    }

    public int getMP() {
        return mp;
    }

    public boolean useMP(int amount) {
        if (mp < amount) {
            System.out.println("Not enough MP!");
            return false;
        }

        mp -= amount;
        return true;
    }

    public void usePotion() {
        if (potions <= 0) {
            System.out.println("No potions remaining!");
            return;
        }

        if (getHP() >= 140) {
            System.out.println("Your HP is already full!");
            return;
        }

        potions--;
        heal(35);

        System.out.println("You recovered 35 HP!");
        System.out.println("Potions remaining: " + potions);
    }

    abstract void specialAttack(Character target);
}
