/* Our group has only used resources indicated below that are allowable. 
Any use of AI followed the course AI Use Policy and is documented in our code. 
The work submitted is our group's, and only our group's work.
*/

import java.util.Scanner;

public class DungeonExplorerOption extends DungeonItem implements GameOption {
    private Scanner scanner;
    private CombatEngine combatEngine; 
    private int currentRoom;

    // Default Constructor
    public DungeonExplorerOption() {
        super("Aether Map", 1, 50); // Calls Parent Constructor (DungeonItem)
        this.scanner = new Scanner(System.in);
        this.combatEngine = new CombatEngine();
        this.currentRoom = 1;
    }

    // Parameterized Constructor
    public DungeonExplorerOption(String name, int rarityScore, int goldValue) {
        super(name, rarityScore, goldValue); // Calls Parent Constructor
        this.scanner = new Scanner(System.in);
        this.combatEngine = new CombatEngine();
        this.currentRoom = 1;
    }

    @Override
    public String getDescription() {
        return "Explore the Shattered Citadel (Maze Navigation, Traps, & Boss Fight)";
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

    /**
     * Room 1: Entrance Hall logic.
     */
    private boolean handleRoomOne() {
        System.out.println("You stand in the Entrance Hall. Shadows flicker across cold stone pillars.");
        System.out.println("1) Move forward toward the Sound of Skittering (Room 2)");
        System.out.println("2) Touch glowing Wall Runes");
        System.out.println("3) Return to Main Menu");
        System.out.print("Choose action: ");

        String choice = scanner.nextLine().trim();

        if (choice.equals("1")) {
            System.out.println("You proceed into the darkness...");
            currentRoom = 2;
        } else if (choice.equals("2")) {
            try {
                // Simulates triggering a custom exception
                throw new TrapTriggeredException("The wall runes erupt in dark energy! Trap triggered!");
            } catch (TrapTriggeredException e) {
                System.out.println("\n[CUSTOM EXCEPTION CAUGHT]: " + e.getMessage());
            }
        } else if (choice.equals("3")) {
            return false; // Exit exploration back to AppManager
        } else {
            System.out.println("Invalid choice.");
        }
        return true;
    }

    /**
     * Room 2: Monster Chamber logic.
     */
    private boolean handleRoomTwo() {
        System.out.println("You enter the Grand Corridor. A Void Crawler drops from the ceiling!");

        try {
            boolean survived = combatEngine.startBattle("Void Crawler", 40, false);
            if (survived) {
                System.out.println("\nWith the monster slain, the path to the Nexus Chamber opens!");
                currentRoom = 3;
            } else {
                return false; // Player defeated, exit loop
            }
        } catch (TrapTriggeredException e) {
            System.out.println("\n[CUSTOM EXCEPTION CAUGHT]: " + e.getMessage());
            return false;
        }
        return true;
    }

    /**
     * Room 3: Final Boss Chamber (Malakor).
     */
    private boolean handleBossRoom() {
        System.out.println("\n*** YOU HAVE ENTERED THE NEXUS CHAMBER ***");
        System.out.println("Malakor, The Void Warden looms before the shattered crystal lattice!");

        try {
            boolean victory = combatEngine.startBattle("Malakor, The Void Warden", 150, true);
            if (victory) {
                System.out.println("\n=======================================================");
                System.out.println("YOU RESTORED THE AETHER NEXUS AND SAVED AETHELGARD!");
                System.out.println("=======================================================");
            }
        } catch (TrapTriggeredException e) {
            System.out.println("\n[CUSTOM EXCEPTION CAUGHT]: " + e.getMessage());
        }

        return false; // End of exploration session
    }
}