/*
 "Our group has only used resources indicated below that are allowable. 
 Any use of AI followed the course AI Use Policy and is documented in our code. 
 The work submitted is our group's, and only our group's work."
 Group Signatures: Mithun, Keniel, Tristan, Kshetragna
 */

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

/**
 * Title: CombatEngine.java
 * Group Project: Text-Based Adventure & Dungeons Explorer
 * 
 * Description:
 * Manages turn-based combat encounters, syncing player actions with items 
 * from the LootVaultOption inventory using a clean switch-case control structure.
 */
public class CombatEngine {
    private Random random;
    private Scanner scanner;

    public CombatEngine() {
        this.random = new Random();
        this.scanner = new Scanner(System.in);
    }

    /**
     * Conducts a turn-based combat encounter using active inventory items.
     * 
     * @param enemyName      Name of the enemy
     * @param enemyHP        Starting health of the enemy
     * @param isBoss         True if fighting Malakor, The Void Warden
     * @param playerInventory ArrayList of LootVaultOption items available to the player
     * @return boolean       True if the player won, false if defeated
     * @throws TrapTriggeredException Thrown when player flees into an active trap
     */
    public boolean startBattle(String enemyName, int enemyHP, boolean isBoss, ArrayList<LootVaultOption> playerInventory) throws TrapTriggeredException {
        int playerHP = 100;
        int maxEnemyHP = enemyHP;
        boolean playerDefending = false;

        System.out.println("\n=== COMBAT ENCOUNTER STARTED ===");
        System.out.println("A wild " + enemyName + " appears!");

        while (playerHP > 0 && enemyHP > 0) {
            System.out.println("\n----------------------------------");
            System.out.println("Player HP: " + playerHP + "/100 | " + enemyName + " HP: " + enemyHP + "/" + maxEnemyHP);

            if (isBoss) {
                if (enemyHP > 100) {
                    System.out.println(">> BOSS PHASE 1: Shadow Strike active!");
                } else if (enemyHP >= 50) {
                    System.out.println(">> BOSS PHASE 2: Aether Shield active! Damage reduced!");
                } else {
                    System.out.println(">> BOSS PHASE 3: Void Collapse! Malakor enters Berserk State!");
                }
            }

            System.out.println("Choose an action:");
            System.out.println("1) Attack");
            System.out.println("2) Defend");
            System.out.println("3) Use Item from Loot Vault");
            System.out.println("4) Flee");
            System.out.print("Enter choice: ");

            String input = scanner.nextLine().trim();

            // Converted action selection to a clean switch statement
            switch (input) {
                case "1" -> {
                    int damage = random.nextInt(11) + 15; // 15 to 25 base damage
                    
                    if (isBoss && enemyHP >= 50 && enemyHP <= 100) {
                        damage /= 2;
                        System.out.println("Malakor's Aether Shield absorbs half your attack!");
                    }

                    enemyHP -= damage;
                    System.out.println("You strike " + enemyName + " for " + damage + " damage!");
                    playerDefending = false;
                }
                case "2" -> {
                    playerDefending = true;
                    System.out.println("You brace yourself for incoming attacks!");
                }
                case "3" -> {
                    if (playerInventory == null || playerInventory.isEmpty()) {
                        System.out.println("Your Loot Vault is empty! No items available to use.");
                    } else {
                        System.out.println("\n--- AVAILABLE INVENTORY ---");
                        for (int i = 0; i < playerInventory.size(); i++) {
                            LootVaultOption item = playerInventory.get(i);
                            System.out.println((i + 1) + ") " + item.getName() + " [" + item.getType() + "]");
                        }
                        System.out.print("Select item number to use (or 0 to cancel): ");
                        try {
                            int itemChoice = Integer.parseInt(scanner.nextLine().trim());
                            if (itemChoice > 0 && itemChoice <= playerInventory.size()) {
                                LootVaultOption chosenItem = playerInventory.get(itemChoice - 1);
                                
                                if (chosenItem.getType().equalsIgnoreCase("Healing") || chosenItem.getHealing() > 0) {
                                    playerHP = Math.min(100, playerHP + chosenItem.getHealing());
                                    System.out.println("Used " + chosenItem.getName() + "! Restored " + chosenItem.getHealing() + " HP.");
                                    playerInventory.remove(itemChoice - 1);
                                } else if (chosenItem.getType().equalsIgnoreCase("Weapon")) {
                                    int bonusDamage = chosenItem.getDamage();
                                    enemyHP -= bonusDamage;
                                    System.out.println("You strike with " + chosenItem.getName() + " for an extra " + bonusDamage + " damage!");
                                } else {
                                    System.out.println("You examine the " + chosenItem.getName() + ", but it cannot be used directly in combat.");
                                }
                            } else {
                                System.out.println("Item selection cancelled.");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid input. Turn skipped.");
                        }
                    }
                    playerDefending = false;
                }
                case "4" -> {
                    if (isBoss || random.nextBoolean()) {
                        throw new TrapTriggeredException("Flee failed! You tripped an unsafe dungeon trap while escaping!");
                    } else {
                        System.out.println("You successfully escaped from battle!");
                        return true;
                    }
                }
                default -> System.out.println("Invalid action! You lost your focus this turn.");
            }

            if (enemyHP <= 0) {
                System.out.println("\n*** VICTORY! You defeated " + enemyName + "! ***");
                return true;
            }

            int enemyDamage = random.nextInt(11) + 10;
            if (isBoss && enemyHP < 50) {
                enemyDamage += 10;
            }

            if (playerDefending) {
                enemyDamage /= 2;
                System.out.println("Your guard reduced incoming damage!");
            }

            playerHP -= enemyDamage;
            System.out.println(enemyName + " attacks you for " + enemyDamage + " damage!");

            if (playerHP <= 0) {
                System.out.println("\n*** GAME OVER! You were vanquished by " + enemyName + ". ***");
                return false;
            }
        }

        return false;
    }
}