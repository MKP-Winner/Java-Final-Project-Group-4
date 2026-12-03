/*
 * "Our group has only used resources indicated below that are allowable. 
 * Any use of AI followed the course AI Use Policy and is documented in our code. 
 * The work submitted is our group's, and only our group's work."
 * 
 * Group Signatures: Mithun, Keniel, Tristan, Kshetragna
 */

/**
 * Title: DungeonItem.java
 * Group Project: Text-Based Adventure & Dungeons Explorer
 * 
 * Description:
 * Abstract parent class for all items, relics, weapons, and inventory objects.
 * Implements Comparable<DungeonItem> to allow sorting items by rarity score.
 */
public abstract class DungeonItem implements Comparable<DungeonItem> {

    // Shared fields accessible to child classes
    protected String name;
    protected String description;
    protected int value;
    protected int rarityScore;

    /**
     * Parameterized Constructor
     * 
     * @param name        Name of the item
     * @param description Lore or detailed description of the item
     * @param value       Gold value of the item
     * @param rarityScore Rarity rating of the item
     */
    public DungeonItem(String name, String description, int value, int rarityScore) {
        this.name = name;
        this.description = description;
        this.value = value;
        this.rarityScore = rarityScore;
    }

    // --- Concrete Getters ---

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public int getValue() {
        return value;
    }

    public int getRarityScore() {
        return rarityScore;
    }

    // --- Concrete Setters ---

    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setValue(int value) {
        this.value = value;
    }

    public void setRarityScore(int rarityScore) {
        this.rarityScore = rarityScore;
    }

    // --- Abstract Methods ---
    // Child classes (like LootVaultOption) are required to provide their own implementation.
    
    public abstract void displayItemInfo();

    public abstract void displayDetails();

    // --- Comparable Implementation ---

    @Override
    public int compareTo(DungeonItem other) {
        // Compares items primarily by their rarity score for sorting
        return Integer.compare(this.rarityScore, other.getRarityScore());
    }
}
