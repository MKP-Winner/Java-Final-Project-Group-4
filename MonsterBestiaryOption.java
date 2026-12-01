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

    /**
     * javadoc for all getters
     * @return returns the stored value for given class variable 
     */
    public int getThreat(){
        return this.threat;
    }

    public int getReward(){
        return this.reward;
    }

    public String getDescription(){
        return this.description;
    }

    /**
     * changes the threat value for a creature
     * @param threat the threat level of the monster
     */
    public void setThreat(int threat){
        this.threat = threat;
    }

    /**
     * changes the reward value for a creature
     * @param reward the reward in gold the player receives for vanquishing the monster 
     */
    public void setReward(int reward){
        this.reward = reward;
    }
    
    /**
     * changes the description of the creature 
     * @param description the description of the monster
     */
    public void setDescription(String description){
        this.description = description;
    }
}
=======
/* Our group has only used resources indicated below that are allowable. 
Any use of AI followed the course AI Use Policy and is documented in our code. 
The work submitted is our group's, and only our group's work.
*/
>>>>>>> 339c42280eb49c86edc09883adcba65b6586194c
