public abstract class LootVaultOption extends DungeonItem implements GameOption {
    private String name = "";
    private String description = "";
    private int value = 0;
    private int rarityScore = 0;
    private int healing = 0;
    private int damage = 0;
    private int defense = 0;
    private String type = "";

    public LootVaultOption(String name, String description, int value, int rarityScore,
                           int healing, int damage, int defense, String type) {
        this.name = name;
        this.description = description;
        this.value = value;
        this.rarityScore = rarityScore;
        this.healing = healing;
        this.damage = damage;
        this.defense = defense;
        this.type = type;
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

    public int getHealing() {
        return healing;
    }

    public int getDamage() {
        return damage;
    }

    public int getDefense() {
        return defense;
    }
    public String getType(){
        return type;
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

    public void setHealing(int healing) {
        this.healing = healing;
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }

    public void setDefense(int defense) {
        this.defense = defense;
    }
    public void setType(String type){
        this.type = type;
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
         if (type.equalsIgnoreCase("Weapon")) {
        System.out.println("Damage: " + damage);
        }
        else if (type.equalsIgnoreCase("Healing")) {
        System.out.println("Healing: " + healing);
        }
        else if (type.equalsIgnoreCase("Armor")) {
        System.out.println("Defense: " + defense);
        }
        else {
        System.out.println("Unknown item type.");
        
        }
    }

    @Override
    public int compareTo(DungeonItem other) {
        return Integer.compare(this.rarityScore, other.getRarityScore());
    }
    @Override
    public void run() {
        this.displayDetails();
    }
}
