import java.util.ArrayList;
public class LootVaultOption extends DungeonItem implements GameOption {
    private ArrayList<DungeonItem> inventory;
    private ArrayList<DungeonItem> discovered;
    private String name = "";
    private String description = "";
    private int value = 0;
    private int rarityScore = 0;
    public LootVaultOption(String name, String description, int value, int rarityScore){
        this.name = name;
        this.description = description;
        this.value = value;
        this.rarityScore = rarityScore;
    }
     @Override
    public String getName() {
        return name;
    }

    @Override
    public String getDescription() {
        return description;
    }

    @Override
    public int getValue() {
        return value;
    }

    @Override
    public int getRarityScore() {
        return rarityScore;
    }

    @Override
    public void setName(String name) {
        this.name = name;
    }

    @Override
    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public void setValue(int value) {
        this.value = value;
    }

    @Override
    public void setRarityScore(int rarityScore) {
        this.rarityScore = rarityScore;
    }

    @Override
    public void displayItemInfo() {
        System.out.println(name + " - Rarity: " + rarityScore
                + " - Value: " + value);
    }

    @Override
    public void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Description: " + description);
        System.out.println("Value: " + value);
        System.out.println("Rarity: " + rarityScore);
    }

    @Override
    public int compareTo(DungeonItem other) {
        return Integer.compare(this.rarityScore, other.getRarityScore());
        }
    public void run(){
        boolean inVault = true;
    }
    public void getItems(){
        for(DungeonItem item : inventory){
            System.out.println(item.getName());
        }
    }



    
}