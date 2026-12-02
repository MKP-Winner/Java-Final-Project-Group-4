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
}
