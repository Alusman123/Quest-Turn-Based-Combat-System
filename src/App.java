import java.util.Random;
import java.util.Scanner;

public class App {
     private static final Scanner input = new Scanner(System.in);
    private static final Random random = new Random();
    private static Hero hero;
    private static int enemyStage = 0;

    public static void main(String[] args) {
        showTitle();
        while (true) {
            System.out.println("\n[1] START GAME\n[2] HOW TO PLAY\n[3] EXIT");
            int choice = readChoice("Choose: ", 1, 3);
            if (choice == 1) startNewGame();
            else if (choice == 2) showInstructions();
            else {
                System.out.println("\nThank you for playing JAVA QUEST. Farewell, adventurer!");
                break;
}
private static void showTitle() {
        System.out.println("\n============================================================");
        System.out.println("                     J A V A   Q U E S T");
        System.out.println("                A TEXT-BASED FANTASY ADVENTURE");
        System.out.println("============================================================");
        System.out.println("        The village burns beneath a crimson sky...");
        System.out.println("          Your journey begins in the ashes.\n");
    }

    private static void showInstructions() {
        System.out.println("\n-------------------- HOW TO PLAY --------------------");
        System.out.println("Choose an action by entering its number.");
        System.out.println("ATTACK deals normal damage. SPECIAL uses MP.");
        System.out.println("POTION restores HP. You have three potions.");
        System.out.println("Defeat the Goblin Scout, Orc Warlord, and Crystal Dragon.");
        System.out.println("-----------------------------------------------------");
    }

    private static void startNewGame() {
        System.out.print("\nEnter your hero's name: ");
        String name = input.nextLine().trim();
        if (name.isEmpty()) name = "Hero";

        System.out.println("\nChoose your class:");
        System.out.println("[1] Knight  - Durable warrior with powerful sword strikes");
        System.out.println("[2] Mage    - Arcane caster with devastating spells");
        System.out.println("[3] Archer  - Agile fighter with precise ranged attacks");
        System.out.println("[4] Angel   - Holy warrior with radiant powers and healing");
        System.out.println("[5] Demon   - Fierce attacker with destructive hellfire");
        String[] classes = {"Knight", "Mage", "Archer", "Angel", "Demon"};
        int selected = readChoice("Select class: ", 1, 5);
        hero = new Hero(name, classes[selected - 1]);
        enemyStage = 0;


 System.out.println("\n" + hero.name + " the " + hero.type + " enters the battlefield!");
        pause(700);
        boolean won = runCampaign();
        if (won) {
            System.out.println("\n************************************************************");
            System.out.println("                         VICTORY!");
            System.out.println("       The Crystal Dragon has fallen. The village is safe!");
            System.out.println("************************************************************");
        } else {
            System.out.println("\n======================= DEFEAT =======================");
            System.out.println("Your journey ends here, but another adventure may begin.");
            System.out.println("=======================================================");
        }
    }

    private static boolean runCampaign() {
        while (enemyStage < 3 && hero.hp > 0) {
            Enemy enemy = createEnemy(enemyStage);
            battleIntro(enemy);
            boolean playerTurn = true;
            while (hero.hp > 0 && enemy.hp > 0) {
                if (playerTurn) {
                    showBattleStatus(enemy);
                    System.out.println("\n[1] ATTACK   [2] SPECIAL   [3] POTION   [4] STATUS");
                    int action = readChoice("Your action: ", 1, 4);
                    if (action == 4) {
                        showBattleStatus(enemy);
                        continue;
                    }
                    if (action == 3) {
                        if (!usePotion()) continue;
                    } else {
                        boolean special = action == 2;
                        if (special && hero.mp < hero.specialCost()) {
                            System.out.println("Not enough MP! You need " + hero.specialCost() + " MP.");
                            continue;
                        }
                        heroAttack(enemy, special);
                    }
                    if (enemy.hp > 0) playerTurn = false;
                } else {
                    enemyAttack(enemy);
                    playerTurn = hero.hp > 0;
                }
            }
            if (hero.hp <= 0) return false;
            System.out.println("\n>>> " + enemy.name + " has been defeated! <<<");
            enemyStage++;
            if (enemyStage < 3) {
                System.out.println("You catch your breath. A stronger foe approaches...");
                pause(900);
            }
        }
        return hero.hp > 0;
    }
