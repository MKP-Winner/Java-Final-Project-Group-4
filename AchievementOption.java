/* Our group has only used resources indicated below that are allowable. 
Any use of AI followed the course AI Use Policy and is documented in our code. 
The work submitted is our group's, and only our group's work.
*/

import java.util.ArrayList;

public class AchievementOption extends DungeonItem implements GameOption {
    //stores the schievemnts that the players unlock, monsters defeacted abd the monsters discovered
    private ArrayList<String> achievements;
    private ArrayList<String> defeatedMonster;
    private ArrayList<String> discoveredMonster;

    //information required for dungeonItem class
    private String name;
    private String description;
    private int value;
    private int rarityScore;

    //tracking the players progress
    private int dungeonsCleared;
    private int rareItemsCollected;
    private int totalGoldValue;
    private boolean FinalBossStatus;

    public AchievementOption() {
        name = "Achievement Tracker";
        description = "Tracks the players achievements";
        value = 0;
        rarityScore = 1;

        achievements = new ArrayList<String>();
        defeatedMonster = new ArrayList<String>();
        discoveredMonster = new ArrayList<String>();

        dungeonsCleared = 0;
        rareItemsCollected = 0;
        totalGoldValue = 0;
        FinalBossStatus = false;
    }

    //returns the name
    @Override 
    public STring getName() {
        return name;
    }

    //return the description
    @Override
    public String getDescription() {
        return description;
    }

    //returns the value
    @Override 
    public int getValue() {
        return value;
    }

    //return the rarity score
    @Override 
    public int getRarityScore() {
        return rarityScore;
    }

    //changing the name
    @Override 
    public void setName(String name) {
        this.name = name;
    }

    //changing the description
    @Override 
    public void setDescription(String desciption) {
        this.description = description;
    }

    //changing the value
    @Override
    public void setValue(int value) {
        this.value = value;
    }

    //chnaging the rarity score
    @Override 
    public void setRarityScore(int rarityScore) {
        this.rarityScore = rarityScore;
    }

    //displays the basic info
    @Override public void displayItemInfo() {
        System.out.println(name);
        System.out.println(description);
    }

    //displays the achievement details
    @Override 
    public void displayDetails() {
        run();
    }

    //displays the achievements
    @Override 
    public void run() {
        System.out.println("\n===== ACHIEVEMENTS =====");
        if (achievements.size() == 0) {
            System.out.println("No achievements unlocked yet.");
        }
        for (int i = 0; i < achievements.size(); i++) {
            System.out.println(i + 1) + ". " + achievements.get(i));
        }
        System.out.println(========================);
    }
    //compares 2 dungeonsItems by the rarity score
    @Override 
    public int compareTo(DungeonItem other) {
        return this.rarityScore - other.getRarityScore();
    }

    //checks the achievements based on the games they earned 
    public void checkAchievements() {
        if (dungeonsCleared >= 1) {
            unlockAchievement("First Step into the Shadows");
        }
        if (dungeonsCleared >= 5) {
            unlockAchievement("Master Cartographer");
        }
        if (discoveredMonster.size() >= 3) {
            unlockAchievement("Monster Hunter");
        }
        if (discoveredMonster.size() >= 10) {
            unlockAchievement("Bestiary Completionist");
        }
        if (FinalBossStatus) {
            unlockAchievement("Void Bane");
        }
        if (rareItemsCollected >= 3) {
            unlockAchievement("Relic Collector");
        }
        if (totalGoldValue > 500) {
            unlockAchievement("Hoarder of Aethegard");
        }
    }
    public void unlockAchievement(String achievement) {
        if (!achievements.contains(achievement)) {
            achievements.add(achievement);
            System.out.println("Achievement unlocked: " + achievement);
        }
    }
}