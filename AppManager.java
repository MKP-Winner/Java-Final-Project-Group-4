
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
        System.out.println("4: other options");
        System.out.println("1: load data");
        System.out.println("1: load data");
        System.out.println("1: load data");
    }
    /** 
     * method to take in a user decision as to what menu option they want to execute 
     * @see DungeonItem#menuSelect()
     */
    public int menuSelect(){
        Scanner userIn = new Scanner(System.in);
        int selection = userIn.nextInt();
        return selection;
    }
    // going to make this a switch case that performs different task based on which menu item was selected
    public void selectionExecute(){

    }
}