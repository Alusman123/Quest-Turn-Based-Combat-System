
import java.util.Random;
import java.util.Scanner;

public class App {

    static Scanner input = new Scanner(System.in);
    static Random random = new Random();

    public static void main(String[] args) {

        System.out.println("---------------------------------");
        System.out.println("          JAVA QUEST");
        System.out.println("    A TEXT-BASED RPG GAME");
        System.out.println("---------------------------------");

        System.out.println("[1] Start Game");
        System.out.println("[2] Exit");
        System.out.print("Choose: ");

        int choice = input.nextInt();
        input.nextLine();

        if (choice == 2) {
            System.out.println("Thanks for playing!");
            return;
        }

        System.out.print("\nEnter Hero Name: ");
        String name = input.nextLine();

        System.out.println("\nChoose your class:");
        System.out.println("[1] Knight");
        System.out.println("[2] Mage");
        System.out.println("[3] Archer");
        System.out.println("[4] Angel");
        System.out.println("[5] Demon");
        System.out.print("Choose: ");

        int heroChoice = input.nextInt();

        Hero hero;

        switch (heroChoice) {
            case 1:
                hero = new Knight(name);
                break;
            case 2:
                hero = new Mage(name);
                break;
            case 3:
                hero = new Archer(name);
                break;
            case 4:
                hero = new Angel(name);
                break;
            case 5:
                hero = new Demon(name);
                break;
            default:
                hero = new Knight(name);
                System.out.println("Invalid choice. Knight selected.");
        }

        System.out.println("\n" + hero.getName() +
                " the " + hero.getType() + " joins the battle!");

        Enemy[] enemies = {
            new Enemy("Goblin Scout", 85, 12, 3),
            new Enemy("Orc Warlord", 145, 17, 7),
            new Enemy("Crystal Dragon", 230, 22, 10)
        };

        for (Enemy enemy : enemies) {

            System.out.println("\n=================================");
            System.out.println("A wild " + enemy.getName() + " appears!");
            System.out.println("=================================");

            while (hero.getHP() > 0 && enemy.getHP() > 0) {

                System.out.println("\n" + hero.getName() +
                        " HP: " + hero.getHP() +
                        " | MP: " + hero.getMP());

                System.out.println(enemy.getName() +
                        " HP: " + enemy.getHP());

                System.out.println("\n[1] Normal Attack");
                System.out.println("[2] Special Attack");
                System.out.println("[3] Use Potion");
                System.out.print("Action: ");

                int action = input.nextInt();

                if (action == 1) {
                    hero.attack(enemy);
                }
                else if (action == 2) {
                    hero.specialAttack(enemy);
                }
                else if (action == 3) {
                    hero.usePotion();
                }
                else {
                    System.out.println("Invalid action!");
                    continue;
                }

                if (enemy.getHP() > 0) {
                    enemy.attack(hero);
                }
            }

            if (hero.getHP() <= 0) {
                System.out.println("\nGAME OVER!");
                return;
            }

            System.out.println("\nYou defeated " + enemy.getName() + "!");
        }

        System.out.println("\n---------------------------------");
        System.out.println("          VICTORY!");
        System.out.println(" You defeated the Crystal Dragon!");
        System.out.println("------------------------------------");
    }


    // ABSTRACTION AND INHERITANCE
    abstract static class Character {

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

        // POLYMORPHISM
        abstract void attack(Character target);
    }


    // HERO PARENT CLASS
    static abstract class Hero extends Character {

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


    // KNIGHT CLASS
    static class Knight extends Hero {

        public Knight(String name) {
            super(name, "Knight", 140, 45, 19, 8);
        }

        void attack(Character target) {
            System.out.println("\nKnight performs a sword strike!");
            target.takeDamage(getAttack() + random.nextInt(8));
        }

      
        void specialAttack(Character target) {
            if (useMP(12)) {
                System.out.println("\nCRIMSON BREAKER!");
                target.takeDamage(getAttack() + 30);
            }
        }
    }


    // MAGE CLASS
    static class Mage extends Hero {

        public Mage(String name) {
            super(name, "Mage", 95, 100, 20
            , 3);
        }

        
        void attack(Character target) {
            System.out.println("\nMage casts an arcane bolt!");
            target.takeDamage(getAttack() + random.nextInt(8));
        }

      
        void specialAttack(Character target) {
            if (useMP(18)) {
                System.out.println("\nARCANE NOVA!");
                target.takeDamage(getAttack() + 35);
            }
        }
    }


    // ARCHER CLASS
    static class Archer extends Hero {

        public Archer(String name) {
            super(name, "Archer", 110, 70, 24
            , 5);
        }

       
        void attack(Character target) {
            System.out.println("\nArcher shoots an arrow!");
            target.takeDamage(getAttack() + random.nextInt(8));
        }

       
        void specialAttack(Character target) {
            if (useMP(18)) {
                System.out.println("\nSTARFALL VOLLEY!");
                target.takeDamage(getAttack() + 28);
            }
        }
    }


    // ANGEL CLASS
    static class Angel extends Hero {

        public Angel(String name) {
            super(name, "Angel", 125, 85, 30, 7);
        }

      
        void attack(Character target) {
            System.out.println("\nAngel strikes with holy light!");
            target.takeDamage(getAttack() + random.nextInt(8));
        }

       
        void specialAttack(Character target) {
            if (useMP(18)) {
                System.out.println("\nCELESTIAL JUDGMENT!");
                target.takeDamage(getAttack() + 25);
                heal(20

                );
                System.out.println("Angel recovers 20 HP!");
            }
        }
    }


    // DEMON CLASS
    static class Demon extends Hero {

        public Demon(String name) {
            super(name, "Demon", 120, 60, 31
            , 5);
        }

        void attack(Character target) {
            System.out.println("\nDemon attacks with fiery claws!");
            target.takeDamage(getAttack() + random.nextInt(8));
        }

        void specialAttack(Character target) {
            if (useMP(12)) {
                System.out.println("\nINFERNAL RAVAGER!");
                target.takeDamage(getAttack() + 32);
            }
        }
    }


    // ENEMY CLASS
    static class Enemy extends Character {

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
}
