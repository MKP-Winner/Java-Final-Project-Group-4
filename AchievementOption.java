/*
 * "Our group has only used resources indicated below that are allowable. 
 * Any use of AI followed the course AI Use Policy and is documented in our code. 
 * The work submitted is our group's, and only our group's work."
 * 
 * Group Signatures: Mithun, Keniel, Tristan, Kshetragna
 */

import java.util.ArrayList;

/**
 * Title: AchievementOption.java
 * Author: Kshetragna
 * Group Project: Text-Based Adventure & Dungeons Explorer
 * 
 * Description:
 * Manages and tracks player milestones, unlocked achievements, defeated monsters, 
 * and discovered creatures during dungeon exploration. Extends DungeonItem and implements GameOption.
 */
public class AchievementOption extends DungeonItem implements GameOption {

    // Stores achievements, defeated monsters, and discovered monsters
    private ArrayList<String> achievements;
    private ArrayList<String> defeatedMonster;
    private ArrayList<String> discoveredMonster;

    /**
     * Default Constructor
     * Passes default values (name, description, value, rarityScore) up to 
     * the abstract DungeonItem parent constructor.
     */
    public AchievementOption() {
        super("Achievement Tracker", "Tracks player achievements unlocked in Aethelgard.", 0, 1);
        
        this.achievements = new ArrayList<String>();
        this.defeatedMonster = new ArrayList<String>();
        this.discoveredMonster = new ArrayList<String>();
        
        // Default unlocked achievements for demonstration
        achievements.add("First Steps: Entered the Citadel of Aethelgard");
        achievements.add("Hazard Survivor: Disarmed or survived a dungeon trap");
        achievements.add("Vanquisher: Defeated a Void Crawler in combat");
    }

    // --- GameOption Interface Methods ---

    @Override
    public String getDescription() {
        return "Achievement Tracker (View Unlocked Milestones & Progress)";
    }

    @Override
    public void run() {
        System.out.println("\n=== CITADEL ACHIEVEMENTS ===");
        displayDetails();
    }

    // --- Abstract DungeonItem Methods Implementation ---

    @Override
    public void displayItemInfo() {
        System.out.println("Item: " + getName() + " | Unlocked Achievements: " + achievements.size());
    }

    @Override
    public void displayDetails() {
        System.out.println("Description: " + super.getDescription());
        System.out.println("\nUnlocked Badges:");
        
        if (achievements.isEmpty()) {
            System.out.println("  [No achievements unlocked yet. Explore the Citadel to earn badges!]");
        } else {
            for (int i = 0; i < achievements.size(); i++) {
                System.out.println("  " + (i + 1) + ". " + achievements.get(i));
            }
        }

        System.out.println("\nMonsters Defeated: " + defeatedMonster.size());
        System.out.println("Monsters Discovered: " + discoveredMonster.size());
        System.out.println("----------------------------------");
    }

    // --- Custom Achievement & Monster Tracking Helper Methods ---

    /**
     * Adds a newly unlocked achievement to the tracker.
     * 
     * @param achievement The achievement title/description to unlock
     */
    public void unlockAchievement(String achievement) {
        if (!achievements.contains(achievement)) {
            achievements.add(achievement);
            System.out.println("\n[ACHIEVEMENT UNLOCKED]: " + achievement);
        }
    }

    public void addDefeatedMonster(String monsterName) {
        if (!defeatedMonster.contains(monsterName)) {
            defeatedMonster.add(monsterName);
        }
    }

    public void addDiscoveredMonster(String monsterName) {
        if (!discoveredMonster.contains(monsterName)) {
            discoveredMonster.add(monsterName);
        }
    }

    public ArrayList<String> getAchievements() {
        return achievements;
    }

    public ArrayList<String> getDefeatedMonster() {
        return defeatedMonster;
    }

    public ArrayList<String> getDiscoveredMonster() {
        return discoveredMonster;
    }
}