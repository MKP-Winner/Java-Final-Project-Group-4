/* Our group has only used resources indicated below that are allowable. 
Any use of AI followed the course AI Use Policy and is documented in our code. 
The work submitted is our group's, and only our group's work.
*/
public abstract class DungeonItem
        implements Comparable<DungeonItem> {

    // Abstract getters
    public abstract String getName();

    public abstract String getDescription();

    public abstract int getValue();

    public abstract int getRarityScore();

    // Abstract setters
    public abstract void setName(String name);

    public abstract void setDescription(String description);

    public abstract void setValue(int value);

    public abstract void setRarityScore(int rarityScore);

    // Abstract display methods
    public abstract void displayItemInfo();

    public abstract void displayDetails();

    // methods for app manager to be implemented within appmanager
    public abstract int menuSelect();
    public abstract void selectionExecute();

    // Abstract comparison method
    @Override
    public abstract int compareTo(DungeonItem other);


