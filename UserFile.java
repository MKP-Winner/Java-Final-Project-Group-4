// AI was used to create this file
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
import java.util.ArrayList;



public class UserFile {

    public static void savePlayer(int id, String name,
                                  int score, int dungeonsCleared) {

        try {
            File file = new File("users.txt");

            // Create users.txt if it does not exist
            file.createNewFile();

            ArrayList<String> players = new ArrayList<String>();

            Scanner input = new Scanner(file);
            boolean found = false;

            // Read existing player information
            while (input.hasNextLine()) {
                String line = input.nextLine();
                String[] info = line.split(",");

                if (info[0].equals(String.valueOf(id))) {

                    line = id + "," + name + "," + score + ","
                            + dungeonsCleared;

                    found = true;
                }

                players.add(line);
            }

            input.close();

            // Add player if they are new
            if (!found) {
                players.add(id + "," + name + "," + score + ","
                        + dungeonsCleared);
            }

            // Save all player information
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
}