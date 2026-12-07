/*
 * "Our group has only used resources indicated below that are allowable. 
 * Any use of AI followed the course AI Use Policy and is documented in our code. 
 * The work submitted is our group's, and only our group's work."
 * 
 * Group Signatures: Mithun, Keniel, Tristan, Kshetragna
 */

import java.util.ArrayList;

/**
 * Title: Main.java
 * Group Project: Text-Based Adventure & Dungeons Explorer
 * 
 * Description:
 * Bootstraps the game, initializes the monster bestiary and loot vault databases,
 * displays the immersive Citadel lore narrative, and launches the AppManager menu.
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("  WELCOME TO THE SHATTERED CITADEL OF AETHELGARD  ");
        System.out.println("==================================================");
        
        // Immersive Citadel Lore & Narrative
        System.out.println("\n[CHRONICLES OF AETHELGARD]:");
        System.out.println("Long before the land fell to ruin, the Citadel of Aethelgard stood as a beacon");
        System.out.println("of magical stability, bound by the Aether Nexus—a massive crystal lattice that");
        System.out.println("regulated the world's natural forces.");
        System.out.println("\nDisaster struck during the Cataclysm of Ashes, when a faction of rogue sorcerers");
        System.out.println("attempted to siphon the Nexus's raw power. The resulting feedback shattered the");
        System.out.println("Citadel into fragmented, shifting shadow-realms, trapping ancient beasts, and");
        System.out.println("twisting the once-noble guardians into corrupted monstrosities.");
        System.out.println("\nYou play as an Aether Bound, a solitary explorer drawn to the ruins by faint");
        System.out.println("residual magic. Your objective is to delve into the treacherous depths, reclaim");
        System.out.println("lost relics, vanquish corrupted beasts in the monster's bestiary, and reach the");
        System.out.println("heart of the Citadel to restore the Aether Nexus before the realm is completely");
        System.out.println("swallowed by the Void.\n");

        // ArrayList containing all the enemies in the game
        ArrayList<MonsterBestiaryOption> bestiary = new ArrayList<>();
        
        bestiary.add(new MonsterBestiaryOption(1, 15, "A scuttling, spider-like creature born from the shadows of the shattered lattice.", "Void Crawler")); 
        bestiary.add(new MonsterBestiaryOption(1, 20, "A gelatinous blob infused with acidic residue from the Citadel's ruined labs.", "Corrupted Slime")); 
        bestiary.add(new MonsterBestiaryOption(2, 30, "A swift flyer that dives from the high ceilings to disorient explorers.", "Shadow Bat"));
        bestiary.add(new MonsterBestiaryOption(2, 45, "The animated remains of an ancient Citadel guard wielding rusted iron weapons.", "Rift Skeleton"));
        bestiary.add(new MonsterBestiaryOption(3, 60, "A scrappy scavenger mutated by raw energy leaks from the Aether Nexus.", "Aether-Corrupted Goblin"));
        bestiary.add(new MonsterBestiaryOption(3, 75, "A dormant statue brought to life by dark magic, possessing heavy armor defense.", "Stone Gargoyle"));
        bestiary.add(new MonsterBestiaryOption(4, 100, "The lingering spirit of a rogue sorcerer who caused the initial Cataclysm of Ashes.", "Phantom Mage"));
        bestiary.add(new MonsterBestiaryOption(4, 130, "A towering brute constructed from jagged, hyper-dense shards of corrupted crystal.", "Crystal Golem"));
        bestiary.add(new MonsterBestiaryOption(4, 140, "A ferocious, hound-like beast of pure darkness that hunts by tracking magical resonance.", "Void Hound"));
        bestiary.add(new MonsterBestiaryOption(5, 200, "An elite, floating apparition that drains the life force of careless adventurers.", "Shadow Wraith"));
        bestiary.add(new MonsterBestiaryOption(5, 1000, "The former Arch-Mage of Aethelgard, now transformed into a towering entity of shadow and crystalline armor guarding the heart of the Citadel.", "Malakor, The Void Warden"));
        
        ArrayList<LootVaultOption> lootVault = new ArrayList<>();
        lootVault.add(new LootVaultOption("Aether-Charged Blade", "A sword humming with residual energy from the shattered nexus lattice.", 150, 3, 0, 10, 0, "Weapon"));
        lootVault.add(new LootVaultOption("Shadow-Piercer Dagger", "A lightweight blade crafted to cut through the dark shrouds of dungeon beasts.", 85, 2, 0, 7, 0, "Weapon"));
        lootVault.add(new LootVaultOption("Crystalline Staff of Aethelgard", "A powerful relic once wielded by the Citadel's arch-mages.", 500, 5, 0, 15, 0, "Weapon"));
        lootVault.add(new LootVaultOption("Iron-Plated Explorer Vest", "Standard-issue leather gear reinforced with iron plates for novice adventurers.", 50, 1, 0, 0, 5, "Armor"));
        lootVault.add(new LootVaultOption("Void-Woven Cloak", "Absorbs minor dark elemental attacks, reducing damage from shadow creatures.", 300, 4, 0, 0, 10, "Armor"));
        lootVault.add(new LootVaultOption("Aether Shield", "Projects a shimmering barrier capable of deflecting heavy boss attacks.", 350, 4, 0, 0, 15, "Armor"));
        lootVault.add(new LootVaultOption("Minor Health Potion", "Restores 30 Health Points during a battle.", 25, 1, 30, 0, 0, "Consumable"));
        lootVault.add(new LootVaultOption("Greater Elixir of Vitality", "Fully restores player health and temporarily boosts defense.", 120, 3, 100, 0, 5, "Consumable"));
        lootVault.add(new LootVaultOption("Smoke Bomb of Escape", "Allows the explorer to successfully flee from a dangerous monster encounter without triggering a penalty.", 40, 2, 0, 0, 0, "Consumable"));
        lootVault.add(new LootVaultOption("Shattered Nexus Fragment", "A glowing piece of the original crystal lattice. Essential for beating the final boss.", 1000, 5, 0, 0, 0, "Relic"));
        lootVault.add(new LootVaultOption("Corrupted Core", "Dropped by elite dungeon monsters; highly sought after by traders.", 600, 4, 0, 0, 0, "Relic"));
        lootVault.add(new LootVaultOption("Ancient Scroll of Aethelgard", "Contains historical lore and hints about the Citadel's hidden chambers.", 75, 2, 0, 0, 0, "Relic"));
        
        // Print out verification
        System.out.println("Loaded " + bestiary.size() + " monsters and " + lootVault.size() + " items into databases.");

        // Start the application manager
        AppManager appManager = new AppManager();
        appManager.selectionExecute();
    }
}