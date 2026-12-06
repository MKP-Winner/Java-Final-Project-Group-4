
/* Our group has only used resources indicated below that are allowable.
Any use of AI followed the course AI Use Policy and is documented in our code.
The work submitted is our group's, and only our group's work.
*/

// AI was used to help write and explain this file.

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class UserFile {

    // Saves player information into users.txt
    public static void savePlayer(int id, String name,
                                  int score, int dungeonsCleared) {

        try {
            File file = new File("users.txt");

            // Creates the file if it does not exist
            file.createNewFile();

            ArrayList<String> players = new ArrayList<String>();

            Scanner input = new Scanner(file);
            boolean found = false;

            // Reads the existing player information
            while (input.hasNextLine()) {

                String line = input.nextLine();
                String[] info = line.split(",");

                // Checks if this player ID already exists
                if (info.length == 4 &&
                    info[0].equals(String.valueOf(id))) {

                    line = id + "," + name + "," + score
                            + "," + dungeonsCleared;

                    found = true;
                }

                players.add(line);
            }

            input.close();

            // Adds a new player if the ID was not found
            if (!found) {
                players.add(id + "," + name + "," + score
                        + "," + dungeonsCleared);
            }

            // Writes all player information back into the file
            FileWriter writer = new FileWriter(file);

            for (int i = 0; i < players.size(); i++) {
                writer.write(players.get(i) + "\n");
            }

            writer.close();

            System.out.println("Player information saved!");

        } catch (IOException e) {
            System.out.println("Error saving player information.");
        }
    }

    // Loads and displays all saved players
    public static void loadPlayers() {

        try {
            File file = new File("users.txt");

            if (!file.exists()) {
                System.out.println("No saved player information found.");
                return;
            }

            Scanner input = new Scanner(file);

            System.out.println("\n===== SAVED PLAYERS =====");

            while (input.hasNextLine()) {

                String line = input.nextLine();
                String[] info = line.split(",");

                if (info.length == 4) {
                    System.out.println("User ID: " + info[0]);
                    System.out.println("Adventurer Name: " + info[1]);
                    System.out.println("Score: " + info[2]);
                    System.out.println("Dungeons Cleared: " + info[3]);
                    System.out.println("-------------------------");
                }
            }

            input.close();

        } catch (IOException e) {
            System.out.println("Error loading player information.");
        }
    }
}
