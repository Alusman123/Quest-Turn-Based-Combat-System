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
        }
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

    private static Enemy createEnemy(int stage) {
        if (stage == 0) return new Enemy("Goblin Scout", 85, 12, 3);
        if (stage == 1) return new Enemy("Orc Warlord", 145, 17, 7);
        return new Enemy("Crystal Dragon", 230, 22, 10);
    }

    private static void battleIntro(Enemy enemy) {
        System.out.println("\n\n==================== BATTLE " + (enemyStage + 1) + " / 3 ====================");
        printBurningVillage();
        System.out.println("A " + enemy.name + " blocks your path!");
        System.out.println("The enemy steps forward through the smoke...");
        pause(650);
    }

    private static void printBurningVillage() {
        System.out.println("  ~~~~~~ ASHES, SMOKE AND FLYING EMBERS ~~~~~~");
    }

    private static void showBattleStatus(Enemy enemy) {
        System.out.println("\n------------------------------------------------------------");
        System.out.println(hero.name + " the " + hero.type + "   HP: " + hero.hp + "/" + hero.maxHP
                + "   MP: " + hero.mp + "/" + hero.maxMP + "   Potions: " + hero.potions);
        System.out.println(enemy.name + "              HP: " + enemy.hp + "/" + enemy.maxHP);
        System.out.println("------------------------------------------------------------");
    }

    private static void heroAttack(Enemy enemy, boolean special) {
        int damage;
        if (special) {
            hero.mp -= hero.specialCost();
            damage = hero.attack + 22 + random.nextInt(10);
            System.out.println("\n*** " + hero.name.toUpperCase() + " UNLEASHES " + hero.specialName() + "! ***");
            showHeroApproach();
            showSpecialEffect();
            if (hero.type.equals("Angel")) {
                int healing = Math.min(12, hero.maxHP - hero.hp);
                hero.hp += healing;
                if (healing > 0) System.out.println("Radiant energy restores " + healing + " HP!");
            }
        } else {
            damage = hero.attack + random.nextInt(8);
            System.out.println("\n" + hero.name + " prepares a " + hero.normalMove() + "!");
            showHeroApproach();
            System.out.println("   >>> " + hero.normalEffect() + " <<<");
        }
        damage = Math.max(1, damage - enemy.defense / (special ? 3 : 2));
        enemy.hp = Math.max(0, enemy.hp - damage);
        System.out.println("HIT! " + enemy.name + " takes " + damage + " damage!");
        pause(500);
    }

    private static void showHeroApproach() {
        System.out.println("   " + hero.name + " spots an opening...");
        System.out.println("   " + hero.name + " rushes toward the enemy!");
        System.out.println("          YOU  --->  --->  --->  ENEMY");
        pause(350);
    }

    private static void showSpecialEffect() {
        switch (hero.type) {
            case "Knight":
                System.out.println("   \u2726 A mighty overhead sword strike releases a crescent shockwave! \u2726");
                System.out.println("                 >>>>>>>  SLAAAAASH!  >>>>>>>"); break;
            case "Mage":
                System.out.println("   A huge arcane sphere gathers, then bursts into swirling magic!");
                System.out.println("                 (((  * * *  BOOOOM!  * * *  )))"); break;
            case "Archer":
                System.out.println("   The Archer leaps back and fires a rapid storm of enchanted arrows!");
                System.out.println("                 >>>  >>>  >>>  >>>  >>>"); break;
            case "Angel":
                System.out.println("   Holy wings spread as a pillar of radiant light crashes down!");
                System.out.println("                 * * *  DIVINE LIGHT  * * *"); break;
            case "Demon":
                System.out.println("   Hellfire gathers around the Demon before a blazing infernal strike!");
                System.out.println("                 ~~~  INFERNO SLASH!  ~~~"); break;
        }
        pause(550);
    }

    private static void enemyAttack(Enemy enemy) {
        System.out.println("\n" + enemy.name + " growls and charges toward " + hero.name + "!");
        System.out.println("          ENEMY  --->  --->  --->  YOU");
        pause(400);
        String move;
        if (enemy.name.equals("Goblin Scout")) move = "lunges with a quick rusty-blade strike";
        else if (enemy.name.equals("Orc Warlord")) move = "swings a massive axe in a heavy arc";
        else move = "unleashes a sweeping crystal-charged breath attack";
        System.out.println("   " + enemy.name + " " + move + "!");
        int damage = Math.max(1, enemy.attack + random.nextInt(7) - hero.defense);
        hero.hp = Math.max(0, hero.hp - damage);
        System.out.println("   IMPACT! You take " + damage + " damage.");
        System.out.println("   " + enemy.name + " retreats to its position.");
        pause(550);
    }

    private static boolean usePotion() {
        if (hero.potions <= 0) {
            System.out.println("You have no potions left!");
            return false;
        }
        if (hero.hp == hero.maxHP) {
            System.out.println("Your HP is already full!");
            return false;
        }
        hero.potions--;
        int healed = Math.min(35, hero.maxHP - hero.hp);
        hero.hp += healed;
        System.out.println("\nYou drink a potion. A warm glow surrounds you.");
        System.out.println("You recover " + healed + " HP. Potions remaining: " + hero.potions);
        return true;
    }

    private static int readChoice(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String value = input.nextLine().trim();
            try {
                int choice = Integer.parseInt(value);
                if (choice >= min && choice <= max) return choice;
            } catch (NumberFormatException ignored) { }
            System.out.println("Please enter a number from " + min + " to " + max + ".");
        }
    }

    private static void pause(long millis) {
        try { Thread.sleep(millis); }
        catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }

    private static class Hero {
        String name, type;
        int maxHP, hp, maxMP, mp, attack, defense, potions = 3;
        Hero(String name, String type) {
            this.name = name; this.type = type;
            switch (type) {
                case "Knight": maxHP = 140; maxMP = 45; attack = 19; defense = 8; break;
                case "Mage": maxHP = 95; maxMP = 100; attack = 15; defense = 3; break;
                case "Archer": maxHP = 110; maxMP = 70; attack = 18; defense = 5; break;
                case "Angel": maxHP = 125; maxMP = 85; attack = 17; defense = 7; break;
                default: maxHP = 120; maxMP = 60; attack = 23; defense = 5; break;
            }
            hp = maxHP; mp = maxMP;
        }
        int specialCost() { return type.equals("Knight") || type.equals("Demon") ? 12 : 18; }
        String specialName() {
            switch (type) {
                case "Knight": return "CRIMSON BREAKER";
                case "Mage": return "ARCANE NOVA";
                case "Archer": return "STARFALL VOLLEY";
                case "Angel": return "CELESTIAL JUDGMENT";
                default: return "INFERNAL RAVAGER";
            }
        }
        String normalMove() {
            switch (type) {
                case "Knight": return "sword charge";
                case "Mage": return "arcane bolt";
                case "Archer": return "quick arrow shot";
                case "Angel": return "radiant staff strike";
                default: return "flaming claw slash";
            }
        }
        String normalEffect() {
            switch (type) {
                case "Knight": return "The blade cuts through the air with a sharp metallic ring";
                case "Mage": return "A glowing bolt of energy bursts against the foe";
                case "Archer": return "The arrow flies straight and strikes its target";
                case "Angel": return "A flash of golden light strikes the enemy";
                default: return "A fiery claw sweeps across the enemy";
            }
        }
    }

    private static class Enemy {
        String name;
        int maxHP, hp, attack, defense;
        Enemy(String name, int hp, int attack, int defense) {
            this.name = name; this.maxHP = hp; this.hp = hp;
            this.attack = attack; this.defense = defense;
        }
    }
}
