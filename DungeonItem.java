public abstract class DungeonItem implements Comparable<DungeonItem>{
    String name = "";
    String description = "";
    int value = 0;
    public DungeonItem(String name,String description, int value){
        this.name = name;
        this.description = description;
        this.value = value;
    }
    public String getName() {
        return this.name;
    }

}