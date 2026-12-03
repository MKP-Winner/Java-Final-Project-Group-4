/*
 * "Our group has only used resources indicated below that are allowable. 
 * Any use of AI followed the course AI Use Policy and is documented in our code. 
 * The work submitted is our group's, and only our group's work."
 * 
 * Group Signatures: Mithun, Keniel, Tristan, Kshetragna
 */

import java.util.Random;
import java.util.Scanner;

/**
 * Title: CombatEngine.java
 * Group Project: Text-Based Adventure & Dungeons Explorer
 * 
 * Description:
 * Manages turn-based combat encounters against citadel monsters and the final boss,
 * handling player actions (attack, defend, heal, flee), damage calculations, 
 * and multi-phase boss mechanics.
 */
public class CombatEngine {
    private Random random;
    private Scanner scanner;

    /**
     * Default Constructor
     * Initializes random number generator and input scanner for combat choices.
     */
    public CombatEngine() {
        this.random = new Random();
        this.scanner = new Scanner(System.in);
    }

    /**
     * Conducts a turn-based combat encounter with a monster or boss.
     * 
     * @param enemyName Name of the enemy
     * @param enemyHP   Starting health of the enemy
     * @param isBoss    True if fighting Malakor, The Void Warden
     * @return boolean  True if the player survived/won, false if defeated
     * @throws TrapTriggeredException Thrown when player flees into an active trap
     */
    public boolean startBattle(String enemyName, int enemyHP, boolean isBoss) throws TrapTriggeredException {
        int playerHP = 100;
        int maxEnemyHP = enemyHP;
        boolean playerDefending = false;

        System.out.println("\n=== COMBAT ENCOUNTER STARTED ===");
        System.out.println("A wild " + enemyName + " appears!");

        while (playerHP > 0 && enemyHP > 0) {
            // Display Combat Status
            System.out.println("\n----------------------------------");
            System.out.println("Player HP: " + playerHP + "/100 | " + enemyName + " HP: " + enemyHP + "/" + maxEnemyHP);

            // Check Boss Phase triggers if fighting Malakor
            if (isBoss) {
                if (enemyHP > 100) {
                    System.out.println(">> BOSS PHASE 1: Shadow Strike active!");
                } else if (enemyHP >= 50) {
                    System.out.println(">> BOSS PHASE 2: Aether Shield active! Damage reduced!");
                } else {
                    System.out.println(">> BOSS PHASE 3: Void Collapse! Malakor enters Berserk State!");
                }
            }

            // Player Turn Options
            System.out.println("Choose an action:");
            System.out.println("1) Attack");
            System.out.println("2) Defend");
            System.out.println("3) Use Health Potion");
            System.out.println("4) Flee");
            System.out.print("Enter choice: ");

            String input = scanner.nextLine().trim();

            if (input.equals("1")) {
                // Player Attack Logic
                int damage = random.nextInt(11) + 15; // 15 to 25 base damage
                
                // Reduce damage if Boss Phase 2 Aether Shield is active
                if (isBoss && enemyHP >= 50 && enemyHP <= 100) {
                    damage /= 2;
                    System.out.println("Malakor's Aether Shield absorbs half your attack!");
                }

                enemyHP -= damage;
                System.out.println("You strike " + enemyName + " for " + damage + " damage!");
                playerDefending = false;

            } else if (input.equals("2")) {
                // Player Defend Logic
                playerDefending = true;
                System.out.println("You brace yourself for incoming attacks!");

            } else if (input.equals("3")) {
                // Healing Item Logic
                int heal = 30;
                playerHP = Math.min(100, playerHP + heal);
                System.out.println("You used a Minor Health Potion! Restored " + heal + " HP.");
                playerDefending = false;

            } else if (input.equals("4")) {
                // Fleeing trigger - throws Custom Exception if fighting a Boss or on bad roll
                if (isBoss || random.nextBoolean()) {
                    throw new TrapTriggeredException("Flee failed! You tripped an unsafe dungeon trap while escaping!");
                } else {
                    System.out.println("You successfully escaped from battle!");
                    return true;
                }
            } else {
                System.out.println("Invalid action! You lost your focus this turn.");
            }

            // Check if Enemy Defeated
            if (enemyHP <= 0) {
                System.out.println("\n*** VICTORY! You defeated " + enemyName + "! ***");
                return true;
            }

            // Enemy Turn Logic
            int enemyDamage = random.nextInt(11) + 10; // 10 to 20 base damage
            if (isBoss && enemyHP < 50) {
                enemyDamage += 10; // Berserk damage boost in Phase 3
            }

            if (playerDefending) {
                enemyDamage /= 2;
                System.out.println("Your guard reduced incoming damage!");
            }

            playerHP -= enemyDamage;
            System.out.println(enemyName + " attacks you for " + enemyDamage + " damage!");

            // Check if Player Defeated
            if (playerHP <= 0) {
                System.out.println("\n*** GAME OVER! You were vanquished by " + enemyName + ". ***");
                return false;
            }
        }

        return false;
    }
}