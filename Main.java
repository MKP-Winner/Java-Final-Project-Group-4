/*
 * "Our group has only used resources indicated below that are allowable. 
 * Any use of AI followed the course AI Use Policy and is documented in our code. 
 * The work submitted is our group's, and only our group's work."
 */
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("  WELCOME TO THE SHATTERED CITADEL OF AETHELGARD  ");
        System.out.println("==================================================");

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

        // Print out the bestiary to verify it works
        System.out.println("\nLoaded " + bestiary.size() + " monsters into the bestiary database.");

        // Start the application manager
        AppManager appManager = new AppManager();
        appManager.menuSelect();
    }
}