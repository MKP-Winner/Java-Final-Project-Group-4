/*
 * "Our group has only used resources indicated below that are allowable. 
 * Any use of AI followed the course AI Use Policy and is documented in our code. 
 * The work submitted is our group's, and only our group's work."
 * 
 * Group Signatures: Mithun, Keniel, Tristan, Kshetragna
 */

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Title: UserFile.java
 * Group Project: Text-Based Adventure & Dungeons Explorer
 * 
 * Description:
 * Handles saving, updating, and loading player progress (ID, name, score, dungeons cleared)
 * to a local flat file using safe try-with-resources management.
 */
public class UserFile {

    /**
     * Saves or updates player information into users.txt
     * 
     * @param id              Player ID
     * @param name            Adventurer name
     * @param score           Current score
     * @param dungeonsCleared Number of dungeons completed
     */
    public static void savePlayer(int id, String name, int score, int dungeonsCleared) {
        File file = new File("users.txt");

        try {
            // Create users.txt if it does not exist
            file.createNewFile();

            ArrayList<String> players = new ArrayList<>();
            boolean found = false;

            // Read existing player information using try-with-resources
            if (file.exists() && file.length() > 0) {
                try (Scanner input = new Scanner(file)) {
                    while (input.hasNextLine()) {
                        String line = input.nextLine();
                        String[] info = line.split(",");

                        // Check if this player ID already exists
                        if (info.length >= 4 && info[0].equals(String.valueOf(id))) {
                            line = id + "," + name + "," + score + "," + dungeonsCleared;
                            found = true;
                        }

                        players.add(line);
                    }
                } // Scanner automatically closes here
            }

            // Add player as a new entry if the ID was not found
            if (!found) {
                players.add(id + "," + name + "," + score + "," + dungeonsCleared);
            }

            // Write all player information back into the file using try-with-resources
            try (FileWriter writer = new FileWriter(file)) {
                for (int i = 0; i < players.size(); i++) {
                    writer.write(players.get(i) + "\n");
                }
            } // FileWriter automatically closes here

            System.out.println("Player information saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving player information: " + e.getMessage());
        }
    }

    /**
     * Loads and displays all saved players from users.txt
     */
    public static void loadPlayers() {
        File file = new File("users.txt");

        if (!file.exists()) {
            System.out.println("No saved player information found.");
            return;
        }

        // Load players using try-with-resources
        try (Scanner input = new Scanner(file)) {
            System.out.println("\n===== SAVED PLAYERS =====");

            while (input.hasNextLine()) {
                String line = input.nextLine();
                String[] info = line.split(",");

                if (info.length >= 4) {
                    System.out.println("User ID:          " + info[0]);
                    System.out.println("Adventurer Name:  " + info[1]);
                    System.out.println("Score:            " + info[2]);
                    System.out.println("Dungeons Cleared: " + info[3]);
                    System.out.println("-------------------------");
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading player information: " + e.getMessage());
        }
    }
}