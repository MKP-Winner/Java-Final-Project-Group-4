/*
 * "Our group has only used resources indicated below that are allowable. 
 * Any use of AI followed the course AI Use Policy and is documented in our code. 
 * The work submitted is our group's, and only our group's work."
 * 
 * Group Signatures: Mithun, Keniel, Tristan, Kshetragna
 */

/**
 * Title: MonsterBestiaryOption.java
 * Author: Tristan
 * Group Project: Text-Based Adventure & Dungeons Explorer
 * 
 * Description:
 * Child class representing individual monster entries in the Citadel bestiary.
 * Extends DungeonItem to inherit core item properties (name, description, value, rarityScore)
 * and implements GameOption for menu compatibility.
 */
public class MonsterBestiaryOption extends DungeonItem implements GameOption {

    /**
     * Default Constructor (used by AppManager for menu registration).
     */
    public MonsterBestiaryOption() {
        super("Monster Bestiary Database", "Catalog of all dangerous creatures in Aethelgard.", 0, 1);
    }

    /**
     * Parameterized Constructor (used when initializing monster objects in Main.java).
     * 
     * @param threat      Threat score (passed as rarityScore to DungeonItem)
     * @param reward      Gold reward (passed as value to DungeonItem)
     * @param description Lore text detailing the creature
     * @param name        Name of the monster
     */
    public MonsterBestiaryOption(int threat, int reward, String description, String name) {
        // Maps parameters directly to DungeonItem's super constructor: (name, description, value, rarityScore)
        super(name, description, reward, threat);
    }

    // --- GameOption Interface Implementation ---

    @Override
    public String getDescription() {
        return "Monster Bestiary (View Encountered Creature Stats & Threat Levels)";
    }

    @Override
    public void run() {
        // Executes display logic when selected from the main menu loop
        displayDetails();
    }

    // --- Abstract DungeonItem Methods Implementation ---

    @Override
    public void displayItemInfo() {
        System.out.println("Monster: " + name + " | Threat Level: " + rarityScore + " | Reward: " + value + " Gold");
    }

    @Override
    public void displayDetails() {
        System.out.println("\n----------------------------------");
        System.out.println("Creature Name: " + name);
        System.out.println("Threat Level:  " + rarityScore);
        System.out.println("Gold Reward:   " + value + " Gold");
        System.out.println("Lore Entry:    " + description);
        System.out.println("----------------------------------");
    }

    // --- Domain Specific Getters & Setters ---

    public int getThreat() {
        return this.rarityScore;
    }

    public int getReward() {
        return this.value;
    }

    public String getBestiaryDescription() {
        return this.description;
    }

    public void setThreat(int threat) {
        this.rarityScore = threat;
    }

    public void setReward(int reward) {
        this.value = reward;
    }
}