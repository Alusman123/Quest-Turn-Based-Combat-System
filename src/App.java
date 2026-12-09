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


