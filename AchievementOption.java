/* Our group has only used resources indicated below that are allowable. 
Any use of AI followed the course AI Use Policy and is documented in our code. 
The work submitted is our group's, and only our group's work.
*/

import java.util.ArrayList;

public class AchievementOption extends DungeonItem implements GameOption {

    //creating variables
    private String name;
    private String description;
    private int value;
    private ArrayList<String> achievements;

    //contructor used to keep track of the players acheievmnets
    public AchievementOption() {
        name = "Achievement Tracker";
        description = "Tracks player achievement";
        value = 0;

        achievements = new ArrayList<String>();
    }

    //getter methods
    public String getName(){
        return name;
    }
    public String getDescription() {
        return description;
    }
    public int getValue(){
        return value;
    }

    //setter methods
    public void setName(String name){
        this.name = name;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public void setValue(int value){
        this.value = value;
    }

    //displays basic info
    public void displayItemInformation() {
        System.out.println(name);
        System.out.println(description);
    }
    //displays all the achievemnets
    public void displayAchievements() {
        System.out.println("Achievements - ");
        
        for (int i = 0; i < achievements.size(); i++) {
            System.out.println(achievements.get(i));
        }

    }
    //comparing all the achievemnt values
    public int compareTo(DungeonItem other) {
        if (value > other.getValue()) {
            return 1;
        }
        else if (value < other.getValue() ) {
            return -1;
        }
        else {
            return 0;
        }
    }

    public void run() {
        displayDetails();
    }
}
