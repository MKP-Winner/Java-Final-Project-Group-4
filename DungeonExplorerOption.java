/*
 "Our group has only used resources indicated below that are allowable. 
 Any use of AI followed the course AI Use Policy and is documented in our code. 
 The work submitted is our group's, and only our group's work."
 Group Signatures: Mithun, Keniel, Tristan, Kshetragna
 */

import java.util.ArrayList;
import java.util.Scanner;

/**
 * Title: DungeonExplorerOption.java
 * Author: Mithun
 * Group Project: Text-Based Adventure & Dungeons Explorer
 * 
 * Description:
 * Manages the core adventure loop, room navigation using modern switch-case syntax,
 * trap triggers, and combat sequences with inventory support.
 */
public class DungeonExplorerOption extends DungeonItem implements GameOption {
    private Scanner scanner;
    private CombatEngine combatEngine; 
    private int currentRoom;
    private ArrayList<LootVaultOption> playerInventory;

    /**
     * Default Constructor
     */
    public DungeonExplorerOption() {
        super("Aether Map", "A magical parchment charting the Citadel ruins.", 50, 1); 
        this.scanner = new Scanner(System.in);
        this.combatEngine = new CombatEngine();
        this.currentRoom = 1;
        this.playerInventory = new ArrayList<>();
        loadDefaultInventory();
    }

    /**
     * Parameterized Constructor accepting shared inventory
     */
    public DungeonExplorerOption(ArrayList<LootVaultOption> sharedInventory) {
        super("Aether Map", "A magical parchment charting the Citadel ruins.", 50, 1); 
        this.scanner = new Scanner(System.in);
        this.combatEngine = new CombatEngine();
        this.currentRoom = 1;
        this.playerInventory = sharedInventory;
    }

    // --- GameOption Interface Methods ---

    @Override
    public String getDescription() {
        return "Explore the Shattered Citadel (Maze Navigation, Traps, & Boss Fight)";
    }

    // --- Abstract DungeonItem Methods Implementation ---

    @Override
    public void displayItemInfo() {
        System.out.println(name + " | Rarity: " + rarityScore + " | Value: " + value);
    }

    @Override
    public void displayDetails() {
        System.out.println("Item: " + name);
        System.out.println("Details: " + description);
    }

    @Override
    public void run() {
        System.out.println("\n=== ENTERING THE CITADEL OF AETHELGARD ===");
        System.out.println("You step through the glowing nexus portal into the crumbling ruins...");

        boolean exploring = true;
        this.currentRoom = 1;

        while (exploring) {
            System.out.println("\n----------------------------------");
            System.out.println("Current Location: Room " + currentRoom + " of 3");

            if (currentRoom == 1) {
                exploring = handleRoomOne();
            } else if (currentRoom == 2) {
                exploring = handleRoomTwo();
            } else if (currentRoom == 3) {
                exploring = handleBossRoom();
            }
        }
    }

    // --- Room Navigation Logic ---

    private boolean handleRoomOne() {
        System.out.println("You stand in the Entrance Hall. Shadows flicker across cold stone pillars.");
        System.out.println("1) Move forward toward the Sound of Skittering (Room 2)");
        System.out.println("2) Touch glowing Wall Runes");
        System.out.println("3) Return to Main Menu");
        System.out.print("Choose action: ");

        String choice = scanner.nextLine().trim();

        // Converted choice handling to a clean switch-case statement
        switch (choice) {
            case "1" -> {
                System.out.println("You proceed into the darkness...");
                currentRoom = 2;
            }
            case "2" -> {
                try {
                    throw new TrapTriggeredException("The wall runes erupt in dark energy! Trap triggered!");
                } catch (TrapTriggeredException e) {
                    System.out.println("\n[CUSTOM EXCEPTION CAUGHT]: " + e.getMessage());
                }
            }
            case "3" -> {
                return false; 
            }
            default -> System.out.println("Invalid choice.");
        }
        return true;
    }

    private boolean handleRoomTwo() {
        System.out.println("You enter the Grand Corridor. A Void Crawler drops from the ceiling!");

        try {
            boolean survived = combatEngine.startBattle("Void Crawler", 40, false, playerInventory);
            if (survived) {
                System.out.println("\nWith the monster slain, the path to the Nexus Chamber opens!");
                currentRoom = 3;
            } else {
                return false; 
            }
        } catch (TrapTriggeredException e) {
            System.out.println("\n[CUSTOM EXCEPTION CAUGHT]: " + e.getMessage());
            return false;
        }
        return true;
    }

    private boolean handleBossRoom() {
        System.out.println("\n*** YOU HAVE ENTERED THE NEXUS CHAMBER ***");
        System.out.println("Malakor, The Void Warden looms before the shattered crystal lattice!");

        try {
            boolean victory = combatEngine.startBattle("Malakor, The Void Warden", 150, true, playerInventory);
            if (victory) {
                System.out.println("\n=======================================================");
                System.out.println("YOU RESTORED THE AETHER NEXUS AND SAVED AETHELGARD!");
                System.out.println("=======================================================");
            }
        } catch (TrapTriggeredException e) {
            System.out.println("\n[CUSTOM EXCEPTION CAUGHT]: " + e.getMessage());
        }

        return false; 
    }

    // --- Helper Method ---

    private void loadDefaultInventory() {
        if (playerInventory.isEmpty()) {
            playerInventory.add(new LootVaultOption("Minor Health Potion", "Restores 30 Health Points", 25, 1, 30, 0, 0, "Healing"));
            playerInventory.add(new LootVaultOption("Sunsteel Longsword", "Sharp blade for combat", 120, 3, 0, 15, 0, "Weapon"));
        }
    }
}