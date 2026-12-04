/*
 "Our group has only used resources indicated below that are allowable. 
 Any use of AI followed the course AI Use Policy and is documented in our code. 
 The work submitted is our group's, and only our group's work."
 Group Signatures: Mithun, Keniel, Tristan, Kshetragna
 */

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
import java.util.ArrayList;

/**
 * Title: UserFile.java
 * Group Project: Text-Based Adventure & Dungeons Explorer
 * 
 * Description:
 * Handles saving and updating player progress (ID, name, score, dungeons cleared)
 * to a local flat file using safe try-with-resources management.
 */
public class UserFile {

    public static void savePlayer(int id, String name,
                                  int score, int dungeonsCleared) {
        File file = new File("users.txt");

        try {
            // Create users.txt if it does not exist
            file.createNewFile();

            ArrayList<String> players = new ArrayList<String>();
            boolean found = false;

            // --- Read existing player information using try-with-resources ---
            try (Scanner input = new Scanner(file)) {
                while (input.hasNextLine()) {
                    String line = input.nextLine();
                    String[] info = line.split(",");

                    // Ensure the line has enough tokens before checking index 0
                    if (info.length > 0 && info[0].equals(String.valueOf(id))) {
                        line = id + "," + name + "," + score + "," + dungeonsCleared;
                        found = true;
                    }

                    players.add(line);
                }
            } // Scanner automatically closes here

            // Add player if they are new
            if (!found) {
                players.add(id + "," + name + "," + score + "," + dungeonsCleared);
            }

            // --- Save all player information using try-with-resources ---
            try (FileWriter writer = new FileWriter(file)) {
                for (int i = 0; i < players.size(); i++) {
                    writer.write(players.get(i) + "\n");
                }
            } // FileWriter automatically closes here

            System.out.println("Player information saved!");

        } catch (IOException e) {
            System.out.println("Error saving player information: " + e.getMessage());
        }
    }
}