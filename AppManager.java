/*
 * "Our group has only used resources indicated below that are allowable. 
 * Any use of AI followed the course AI Use Policy and is documented in our code. 
 * The work submitted is our group's, and only our group's work."
 * 
 * Group Signatures: Mithun, Keniel, Tristan, Kshetragna
 */

import java.util.Scanner;

/**
 * Title: AppManager.java
 * Group Project: Text-Based Adventure & Dungeons Explorer
 * 
 * Description:
 * Manages the main application menu loop, user input selections, 
 * and routes execution to feature options (Explorer, Bestiary, Vault, Achievements).
 */
public class AppManager {

    // --- Class Variables ---
    private int id;
    private String name;
    private int score;
    private int dungeonsCleared;

    // Instance options for different game features
    private AchievementOption achievementOption = new AchievementOption();
    private DungeonExplorerOption explorerOption = new DungeonExplorerOption();
    private MonsterBestiaryOption bestiaryOption = new MonsterBestiaryOption();
    private LootVaultOption lootVaultOption = new LootVaultOption();

    /**
     * Method to display the menu options to the user
     */
    public void displayMenu() {
        System.out.println("\n==================================");
        System.out.println("          CITADEL MENU            ");
        System.out.println("==================================");
        System.out.println("1: Load Player Data");
        System.out.println("2: Save Player Data");
        System.out.println("3: Start Adventure (Dungeon Explorer)");
        System.out.println("4: View Monster Bestiary");
        System.out.println("5: View Loot & Relic Vault");
        System.out.println("6: View Achievements");
        System.out.println("7: Exit Game");
        System.out.print("Enter choice (1-7): ");
    }

    /**
     * Method to take in a user decision as to what menu option they want to execute
     */
    public int menuSelect(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Please enter a number between 1 and 7.");
            scanner.next(); // consume invalid token
            System.out.print("Enter choice (1-7): ");
        }
        int selection = scanner.nextInt();
        scanner.nextLine(); // consume remaining newline
        return selection;
    }

    /**
     * Method to take player information
     */
    public void enterPlayerInformation(Scanner scanner) {
        System.out.print("Please enter the player's user ID: ");
        while (!scanner.hasNextInt()) {
            System.out.println("Invalid ID. Please enter a valid integer ID:");
            scanner.next();
        }
        id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Please enter the adventurer name: ");
        name = scanner.nextLine();

        System.out.print("Enter Score: ");
        while (!scanner.hasNextInt()) {
            System.out.println("Invalid score. Enter a valid integer:");
            scanner.next();
        }
        score = scanner.nextInt();

        System.out.print("Enter dungeons cleared: ");
        while (!scanner.hasNextInt()) {
            System.out.println("Invalid number. Enter a valid integer:");
            scanner.next();
        }
        dungeonsCleared = scanner.nextInt();
        scanner.nextLine(); // consume newline
    }

    /**
     * Method that checks user input to execute attached functionality in a continuous loop.
     */
    public void selectionExecute() {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("\nWelcome, Explorer! Accessing the Citadel App Manager...");

        do {
            displayMenu();
            int choice = menuSelect(scanner);

            try {
                switch (choice) {
                    case 1 -> UserFile.loadPlayers();
                    case 2 -> {
                        enterPlayerInformation(scanner);
                        UserFile.savePlayer(id, name, score, dungeonsCleared);
                    }
                    case 3 -> explorerOption.run();  // Start dungeon exploration
                    case 4 -> bestiaryOption.run();  // View monster bestiary database
                    case 5 -> lootVaultOption.run(); // View inventory and vault items
                    case 6 -> achievementOption.run(); // View achievements
                    case 7 -> {
                        System.out.println("Exiting Citadel of Aethelgard. Farewell, Explorer!");
                        running = false;
                    }
                    default -> System.out.println("[ERROR]: Invalid menu option. Please choose between 1 and 7.");
                }
            } catch (Exception e) {
                System.out.println("[ERROR]: An unexpected error occurred: " + e.getMessage());
            }
        } while (running);
    }
}