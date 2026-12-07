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
 * Title: DungeonExplorerOption.java
 * Author: Mithun
 * Group Project: Text-Based Adventure & Dungeons Explorer
 * 
 * Description:
 * Manages an expanded multi-room dungeon crawl featuring all 11 bestiary monsters,
 * interactive treasure chests for weapon/armor upgrades, trap hazards, and the final boss fight.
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
        return "Explore the Shattered Citadel (Expanded Rooms, Chests, All Monsters & Boss)";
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
        System.out.println("\n=== ENTERING THE SHATTERED CITADEL OF AETHELGARD ===");
        System.out.println("You step through the glowing nexus portal into the crumbling ruins...");

        boolean exploring = true;
        this.currentRoom = 1;

        while (exploring) {
            System.out.println("\n--------------------------------------------------");
            System.out.println("Current Location: Room " + currentRoom + " of 6");

            switch (currentRoom) {
                case 1 -> exploring = handleRoomOne();
                case 2 -> exploring = handleRoomTwo();
                case 3 -> exploring = handleRoomThree();
                case 4 -> exploring = handleRoomFour();
                case 5 -> exploring = handleRoomFive();
                case 6 -> {
                    exploring = handleBossRoom();
                }
                default -> {
                    System.out.println("You have wandered beyond the map boundaries.");
                    exploring = false;
                }
            }
        }
    }

    // --- Expanded Room Navigation & Encounter Logic ---

    private boolean handleRoomOne() {
        System.out.println("\n[Room 1: The Entrance Hall]");
        System.out.println("Shadows flicker across cold stone pillars. A scuttling sound echoes nearby.");
        System.out.println("1) Fight the lurking Void Crawler (HP: 40)");
        System.out.println("2) Investigate an old stone Chest in the corner");
        System.out.println("3) Touch glowing Wall Runes (Caution: Trap Risk)");
        System.out.println("4) Return to Main Menu");
        System.out.print("Choose action: ");

        String choice = scanner.nextLine().trim();

        switch (choice) {
            case "1" -> {
                try {
                    boolean survived = combatEngine.startBattle("Void Crawler", 40, false, playerInventory);
                    if (survived) {
                        System.out.println("\nYou cleared Room 1! A stone archway opens to Room 2.");
                        currentRoom = 2;
                    } else {
                        return false;
                    }
                } catch (TrapTriggeredException e) {
                    System.out.println("\n[CUSTOM EXCEPTION CAUGHT]: " + e.getMessage());
                    return false;
                }
            }
            case "2" -> {
                System.out.println("\nYou unlock the stone chest and find a Corrupted Slime guarding it!");
                try {
                    boolean survived = combatEngine.startBattle("Corrupted Slime", 45, false, playerInventory);
                    if (survived) {
                        LootVaultOption foundWeapon = new LootVaultOption("Shadow-Piercer Dagger", "Lightweight blade", 85, 2, 0, 7, 0, "Weapon");
                        playerInventory.add(foundWeapon);
                        System.out.println("\n[CHEST OPENED]: Obtained " + foundWeapon.getName() + "!");
                    } else {
                        return false;
                    }
                } catch (TrapTriggeredException e) {
                    System.out.println("\n[CUSTOM EXCEPTION CAUGHT]: " + e.getMessage());
                    return false;
                }
            }
            case "3" -> {
                try {
                    throw new TrapTriggeredException("The wall runes erupt in dark energy! Trap triggered!");
                } catch (TrapTriggeredException e) {
                    System.out.println("\n[CUSTOM EXCEPTION CAUGHT]: " + e.getMessage());
                }
            }
            case "4" -> {
                return false;
            }
            default -> System.out.println("Invalid choice. Try again.");
        }
        return true;
    }

    private boolean handleRoomTwo() {
        System.out.println("\n[Room 2: The Ruined Labs & Corridors]");
        System.out.println("Swirling vapors rise from cracked alchemical vats. Bats shriek from the ceiling.");
        System.out.println("1) Face the Shadow Bat & Rift Skeleton patrols");
        System.out.println("2) Search the Alchemist's supply crate");
        System.out.println("3) Retreat to Room 1");
        System.out.print("Choose action: ");

        String choice = scanner.nextLine().trim();

        switch (choice) {
            case "1" -> {
                try {
                    boolean survivedBat = combatEngine.startBattle("Shadow Bat", 50, false, playerInventory);
                    if (survivedBat) {
                        boolean survivedSkeleton = combatEngine.startBattle("Rift Skeleton", 65, false, playerInventory);
                        if (survivedSkeleton) {
                            System.out.println("\nYou defeated both patrols! The path to Room 3 opens.");
                            currentRoom = 3;
                        } else { return false; }
                    } else { return false; }
                } catch (TrapTriggeredException e) {
                    System.out.println("\n[CUSTOM EXCEPTION CAUGHT]: " + e.getMessage());
                    return false;
                }
            }
            case "2" -> {
                LootVaultOption potion = new LootVaultOption("Minor Health Potion", "Restores 30 HP", 25, 1, 30, 0, 0, "Healing");
                playerInventory.add(potion);
                System.out.println("\n[SUPPLY CRATE]: You found a " + potion.getName() + "!");
            }
            case "3" -> currentRoom = 1;
            default -> System.out.println("Invalid choice.");
        }
        return true;
    }

    private boolean handleRoomThree() {
        System.out.println("\n[Room 3: The Vault Corridors]");
        System.out.println("Goblins and animated gargoyle statues block the iron-reinforced passage.");
        System.out.println("1) Battle Aether-Corrupted Goblin & Stone Gargoyle");
        System.out.println("2) Open the Armory Chest");
        System.out.println("3) Return to Room 2");
        System.out.print("Choose action: ");

        String choice = scanner.nextLine().trim();

        switch (choice) {
            case "1" -> {
                try {
                    boolean survivedGoblin = combatEngine.startBattle("Aether-Corrupted Goblin", 70, false, playerInventory);
                    if (survivedGoblin) {
                        boolean survivedGargoyle = combatEngine.startBattle("Stone Gargoyle", 85, false, playerInventory);
                        if (survivedGargoyle) {
                            System.out.println("\nYou conquered the corridor! Proceeding to Room 4.");
                            currentRoom = 4;
                        } else { return false; }
                    } else { return false; }
                } catch (TrapTriggeredException e) {
                    System.out.println("\n[CUSTOM EXCEPTION CAUGHT]: " + e.getMessage());
                    return false;
                }
            }
            case "2" -> {
                LootVaultOption armor = new LootVaultOption("Aether Shield", "Projects barrier", 350, 4, 0, 0, 15, "Armor");
                playerInventory.add(armor);
                System.out.println("\n[ARMORY CHEST]: You discovered an " + armor.getName() + "!");
            }
            case "3" -> currentRoom = 2;
            default -> System.out.println("Invalid choice.");
        }
        return true;
    }

    private boolean handleRoomFour() {
        System.out.println("\n[Room 4: The Shimmering Archives]");
        System.out.println("Ancient scrolls float in mid-air amidst arcane wards. Dangerous entities guard the chamber.");
        System.out.println("1) Fight Phantom Mage, Crystal Golem, and Void Hound");
        System.out.println("2) Search the Grand Scholar's desk");
        System.out.println("3) Return to Room 3");
        System.out.print("Choose action: ");

        String choice = scanner.nextLine().trim();

        switch (choice) {
            case "1" -> {
                try {
                    if (combatEngine.startBattle("Phantom Mage", 90, false, playerInventory) &&
                        combatEngine.startBattle("Crystal Golem", 110, false, playerInventory) &&
                        combatEngine.startBattle("Void Hound", 125, false, playerInventory)) {
                        System.out.println("\nYou triumphed over the Archives! Ascending to Room 5.");
                        currentRoom = 5;
                    } else { return false; }
                } catch (TrapTriggeredException e) {
                    System.out.println("\n[CUSTOM EXCEPTION CAUGHT]: " + e.getMessage());
                    return false;
                }
            }
            case "2" -> {
                LootVaultOption elixir = new LootVaultOption("Greater Elixir of Vitality", "Full heal", 120, 3, 100, 0, 5, "Consumable");
                playerInventory.add(elixir);
                System.out.println("\n[DESK LOOT]: Found " + elixir.getName() + "!");
            }
            case "3" -> currentRoom = 3;
            default -> System.out.println("Invalid choice.");
        }
        return true;
    }

    private boolean handleRoomFive() {
        System.out.println("\n[Room 5: The Abyss Threshold]");
        System.out.println("Cold, impenetrable darkness swirls here. An elite guardian blocks the final door.");
        System.out.println("1) Challenge the Shadow Wraith");
        System.out.println("2) Return to Room 4");
        System.out.print("Choose action: ");

        String choice = scanner.nextLine().trim();

        switch (choice) {
            case "1" -> {
                try {
                    boolean survived = combatEngine.startBattle("Shadow Wraith", 150, false, playerInventory);
                    if (survived) {
                        System.out.println("\nThe Wraith disintegrates! The gateway to the Nexus Chamber opens.");
                        currentRoom = 6;
                    } else { return false; }
                } catch (TrapTriggeredException e) {
                    System.out.println("\n[CUSTOM EXCEPTION CAUGHT]: " + e.getMessage());
                    return false;
                }
            }
            case "2" -> currentRoom = 4;
            default -> System.out.println("Invalid choice.");
        }
        return true;
    }

    private boolean handleBossRoom() {
        System.out.println("\n*** ROOM 6: THE NEXUS CHAMBER ***");
        System.out.println("Malakor, The Void Warden looms before the shattered crystal lattice!");

        try {
            boolean victory = combatEngine.startBattle("Malakor, The Void Warden", 200, true, playerInventory);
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