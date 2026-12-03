/*
 * "Our group has only used resources indicated below that are allowable. 
 * Any use of AI followed the course AI Use Policy and is documented in our code. 
 * The work submitted is our group's, and only our group's work."
 * 
 * Group Signatures: Mithun, Keniel, Tristan, Kshetragna
 */

import java.util.ArrayList;

/**
 * Title: LootVaultOption.java
 * Author: Keniel
 * Group Project: Text-Based Adventure & Dungeons Explorer
 * 
 * Description:
 * Manages inventory items, weapons, armor, and potions collected during exploration.
 * Extends abstract DungeonItem and implements GameOption for menu control.
 */
public class LootVaultOption extends DungeonItem implements GameOption {

    // Unique fields specific to LootVaultOption items
    private int healing;
    private int damage;
    private int defense;
    private String type;
    private ArrayList<DungeonItem> vaultInventory;

    /**
     * Default Constructor (Used by AppManager for main menu registration)
     */
    public LootVaultOption() {
        super("Loot Vault", "Vault containing collected equipment, weapons, and relics.", 0, 1);
        this.healing = 0;
        this.damage = 0;
        this.defense = 0;
        this.type = "Vault";
        this.vaultInventory = new ArrayList<>();
        loadSampleVault();
    }

    /**
     * Parameterized Constructor (Used when creating specific items)
     */
    public LootVaultOption(String name, String description, int value, int rarityScore,
                           int healing, int damage, int defense, String type) {
        // Pass shared fields to abstract DungeonItem parent constructor
        super(name, description, value, rarityScore);
        this.healing = healing;
        this.damage = damage;
        this.defense = defense;
        this.type = type;
        this.vaultInventory = new ArrayList<>();
    }

    // --- GameOption Interface Methods ---

    @Override
    public String getDescription() {
        // Returned title for AppManager main menu display
        return "Loot & Relic Vault (Manage Collected Items & Gear)";
    }

    @Override
    public void run() {
        System.out.println("\n=== CITADEL LOOT & RELIC VAULT ===");
        if (vaultInventory != null && !vaultInventory.isEmpty()) {
            System.out.println("Current Inventory Contents:");
            for (int i = 0; i < vaultInventory.size(); i++) {
                System.out.print((i + 1) + ". ");
                vaultInventory.get(i).displayItemInfo();
            }
        } else {
            displayDetails();
        }
    }

    // --- Abstract DungeonItem Methods Implementation ---

    @Override
    public void displayItemInfo() {
        System.out.println(name + " | Type: " + type + " | Rarity: " + rarityScore + " | Value: " + value + " Gold");
    }

    @Override
    public void displayDetails() {
        System.out.println("\n----------------------------------");
        System.out.println("Item Name:   " + name);
        System.out.println("Description: " + super.getDescription());
        System.out.println("Gold Value:  " + value);
        System.out.println("Rarity:      " + rarityScore);
        System.out.println("Type:        " + type);

        if (type.equalsIgnoreCase("Weapon")) {
            System.out.println("Damage:      +" + damage);
        } else if (type.equalsIgnoreCase("Healing")) {
            System.out.println("Healing:     +" + healing + " HP");
        } else if (type.equalsIgnoreCase("Armor")) {
            System.out.println("Defense:     +" + defense);
        }
        System.out.println("----------------------------------");
    }

    // --- Unique Getters and Setters ---

    public int getHealing() { return healing; }
    public int getDamage() { return damage; }
    public int getDefense() { return defense; }
    public String getType() { return type; }

    public void setHealing(int healing) { this.healing = healing; }
    public void setDamage(int damage) { this.damage = damage; }
    public void setDefense(int defense) { this.defense = defense; }
    public void setType(String type) { this.type = type; }

    // --- Helper Method ---

    private void loadSampleVault() {
        vaultInventory.add(new LootVaultOption("Minor Health Potion", "Restores 25 HP", 15, 1, 25, 0, 0, "Healing"));
        vaultInventory.add(new LootVaultOption("Sunsteel Longsword", "Forged in ancient solar flame", 120, 3, 0, 35, 0, "Weapon"));
        vaultInventory.add(new LootVaultOption("Rift-Guard Cuirass", "Heavy plate armor crafted from void crystals", 200, 4, 0, 0, 45, "Armor"));
    }
}