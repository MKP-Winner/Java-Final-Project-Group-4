/*
 "Our group has only used resources indicated below that are allowable. 
 Any use of AI followed the course AI Use Policy and is documented in our code. 
 The work submitted is our group's, and only our group's work."
 Group Signatures: Mithun, Keniel, Tristan, Kshetragna
 */

public class TrapTriggeredException extends Exception {
    public TrapTriggeredException() {
        super("A hidden dungeon trap was triggered by an invalid action!");
    }

    /**
     * Parameterized constructor that accepts a custom error message.
     * 
     * @param message Detailed description of the trap event
     */
    
    public TrapTriggeredException(String message) {
        super(message);
    }
}