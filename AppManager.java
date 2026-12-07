/*
 "Our group has only used resources indicated below that are allowable. 
 Any use of AI followed the course AI Use Policy and is documented in our code. 
 The work submitted is our group's, and only our group's work."
 Group Signatures: Mithun, Keniel, Tristan, Kshetragna
 */

import java.util.ArrayList;
import java.util.Scanner;
public class AppManager{

    /**
     * method to display the menu options to the user
     */
    public void displayMenu(){
        System.out.println("1: load data");
        System.out.println("2: save data");
        System.out.println("3: start adventure");
        System.out.println("4: bestiary");
        System.out.println("5: inventory");
        System.out.println("6: achievements");
    }

    /**
     * method to take in a user decision as to what menu option they want to execute
     */
    public int menuSelect(){
        Scanner userIn = new Scanner(System.in);
        int selection = userIn.nextInt();
        return selection;
    }

    //method to take players informaton
    public void enterPlayerInformation() {
        Scanner userIn = new Scanner(System.in);
        System.out.print("Please enter the player's user Id: ");
        id = userIn.nextInt();
        userIn.nextLine();
        System.out.print("Please ener the adventurer name: ");
        name = userIn.nextLine();
        System.out.print("Enter Score: ");
        score = userIn.nextInt();
        System.out.print("Enter dungeons cleared: ");
        dungeonsCleared = userIn.nextInt();
    }

    //variables
    private int id;
    private String name;
    private int score;
    private int dungeonsCleared;
    private AchievementOption achievementOption = new AchievementOption();

    /**    (non-Javadoc) 
     * method that checks user input to actually execute attached functionality 
     * @see DungeonItem#selectionExecute()
     */
    public void selectionExecute(ArrayList<LootVaultOption> lootVault, ArrayList<MonsterBestiaryOption> bestiary){
        boolean repeat = false;
        do{ 
            try{
             switch(menuSelect()){
                case 1 -> UserFile.loadPlayers();// code to load data from save file
                case 2 -> {enterPlayerInformation();
                    UserFile.savePlayer(id, name, score, dungeonsCleared);}// code to save data from save file
                case 3 -> DungeonExplorerOption();// code to start the game
                case 4 -> for (int i = 0; i < bestiary.size(); i++){
                            bestiary.get(i);
                        };// code to open up the bestiary
                case 5 -> for (int i = 0; i < lootVault.size(); i++){
                            lootVault.get(i);
                        };// code to open up discovered items
                case 6 -> achievementOption.run();// code to view achievements 
                default ->  throw new RuntimeException("invalid menu option try again");
            }
            }catch(Exception e){
                repeat = true;
            }
        }while(repeat);
    }
}