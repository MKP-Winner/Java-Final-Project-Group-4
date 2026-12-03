
/* Our group has only used resources indicated below that are allowable. 
Any use of AI followed the course AI Use Policy and is documented in our code. 
The work submitted is our group's, and only our group's work.
*/
import java.util.Scanner;
public abstract class AppManager extends DungeonItem{

    public int compareTo(DungeonItem d){
        return 1; // make proper comparison later 
    }
    /**
     * 
     */
    public void displayMenu(){
        System.out.println("1: load data");
        System.out.println("2: save data");
        System.out.println("3: start adventure");
        System.out.println("4: bestiary");
        System.out.println("5: inventory");
        System.out.println("6: achievements");
    }
    /**     (non-Javadoc)
     * method to take in a user decision as to what menu option they want to execute 
     * @see DungeonItem#menuSelect()
     */
    public int menuSelect(){
        Scanner userIn = new Scanner(System.in);
        int selection = userIn.nextInt();
        return selection;
    }

    //variables
    private int id;
    private String name;
    private int score;
    private int dungeonsCleared;
    
    /**    (non-Javadoc)
     * method that checks user input to actually execute attached functionality 
     * @see DungeonItem#selectionExecute()
     */
    public void selectionExecute(){
        boolean repeat = false;
        do{
            try{
             switch(menuSelect()){
                case 1 -> System.out.println("filler");// code to load data from save file
                case 2 -> UserFile.savePlayer(id, name, score, dungeonsCleared);// code to save data from save file
                case 3 -> System.out.println("filler");// code to start the game
                case 4 -> System.out.println("filler");// code to open up the bestiary
                case 5 -> System.out.println("filler");// code to open up discovered items
                case 6 -> System.out.println("filler");// code to view achievements 
                default ->  throw new RuntimeException("invalid menu option try again");
            }
            }catch(Exception e){
                repeat = true;
            }
        }while(repeat);
    }
}