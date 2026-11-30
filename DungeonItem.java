public abstract class DungeonItem implements Comparable<DungeonItem>{
    
    //abstract for each class to implement it's own version of compare to
    public abstract int compareTo(DungeonItem d);

    /**
     * 
     * @return returns an integer that determines which menu option the user wanted to execute 
     */
    public abstract int menuSelect();
    //depending on what is selected runs different other class to do the thing
    public abstract void selectionExecute();
}