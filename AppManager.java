/*
 * "Our group has only used resources indicated below that are allowable. 
 * Any use of AI followed the course AI Use Policy and is documented in our code. 
 * The work submitted is our group's, and only our group's work."
 * 
 * Group Signatures: Mithun, Keniel, Tristan, Kshetragna
 */

import java.util.ArrayList;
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

    // Variables for player data saving/loading
    private int id;
    private String name;
    private int score;
    private int dungeonsCleared;

    // Instance options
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
        dungeonsCleared = userIn.nextInt();
    }

    //variables
    private int id;
    private String name;
    private int score;
    private int dungeonsCleared;
    private AchievementOption achievementOption = new AchievementOption();

    /**    (non-Javadoc) 
     * method that checks user input to actually execute attached functionality 
     * @see DungeonItem#selectionExecute()
     */
    public void selectionExecute(){
        boolean repeat = false;
        do{ 
            try{
             switch(menuSelect()){
                case 1 -> UserFile.loadPlayers();// code to load data from save file
                case 2 -> {enterPlayerInformation();
                    UserFile.savePlayer(id, name, score, dungeonsCleared);}// code to save data from save file
                case 3 -> System.out.println("filler");// code to start the game
                case 4 -> System.out.println("filler");// code to open up the bestiary
                case 5 -> System.out.println("filler");// code to open up discovered items
                case 6 -> achievementOption.run();// code to view achievements 
                default ->  throw new RuntimeException("invalid menu option try again");
            }
            }catch(Exception e){
                repeat = true;
            }
        }
    }
}