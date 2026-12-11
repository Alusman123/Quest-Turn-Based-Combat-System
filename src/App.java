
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
            case 1: hero = new Knight(name); break;
            case 2: hero = new Mage(name); break;
            case 3: hero = new Archer(name); break;
            case 4: hero = new Angel(name); break;
            case 5: hero = new Demon(name); break;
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
        System.out.println("---------------------------------");
    }
}
