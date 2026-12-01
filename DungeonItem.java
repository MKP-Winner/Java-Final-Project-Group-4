public abstract class DungeonItem implements Comparable<DungeonItem>{
    
    public abstract int compareTo(DungeonItem d);
    public abstract int menuSelect();
    public abstract void selectionExecute();
}