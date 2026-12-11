
public abstract class Character {

    private String name;
    private int hp;
    private int attack;
    private int defense;

    public Character(String name, int hp, int attack, int defense) {
        this.name = name;
        this.hp = hp;
        this.attack = attack;
        this.defense = defense;
    }

    public String getName() {
        return name;
    }

    public int getHP() {
        return hp;
    }

    public int getAttack() {
        return attack;
    }

    public int getDefense() {
        return defense;
    }

    public void takeDamage(int damage) {
        int actualDamage = Math.max(1, damage - defense);
        hp = Math.max(0, hp - actualDamage);

        System.out.println(name + " takes " +
                actualDamage + " damage!");
    }

    public void heal(int amount) {
        hp += amount;
    }

    abstract void attack(Character target);
}
