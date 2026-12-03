/* Our group has only used resources indicated below that are allowable. 
Any use of AI followed the course AI Use Policy and is documented in our code. 
The work submitted is our group's, and only our group's work.
*/
public abstract class MonsterBestiaryOption extends DungeonItem{
    private int threat = 0;
    private int reward = 0;
    private String description = "";

    public MonsterBestiaryOption(int threat, int reward, String description ){
        this.threat = threat;
        this.reward = reward;
        this.description = description;
    }

    @Override
    public void run() {
        // Executes display logic when selected from the main menu loop
        displayDetails();
    }

    // --- Abstract DungeonItem Methods Implementation ---

    @Override
    public void displayItemInfo() {
        System.out.println("Monster: " + name + " | Threat Level: " + rarityScore + " | Reward: " + value + " Gold");
    }

    @Override
    public void displayDetails() {
        System.out.println("\n----------------------------------");
        System.out.println("Creature Name: " + name);
        System.out.println("Threat Level:  " + rarityScore);
        System.out.println("Gold Reward:   " + value + " Gold");
        System.out.println("Lore Entry:    " + description);
        System.out.println("----------------------------------");
    }

    // --- Domain Specific Getters & Setters ---

    public int getThreat() {
        return this.rarityScore;
    }

    public int getReward() {
        return this.value;
    }

    public String getBestiaryDescription() {
        return this.description;
    }

    public void setThreat(int threat) {
        this.rarityScore = threat;
    }

    public void setReward(int reward) {
        this.value = reward;
    }