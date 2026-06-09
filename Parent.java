import java.time.LocalTime;

/**
 * The Parent class extends the Player class and adds functionality for controlling
 * and managing the player's play time. This includes setting time limits, checking
 * if the player is allowed to play within a given time block, and managing the 
 * player's statistics like play time.
 */
public class Parent extends Player {
    private int playTime; // current play time for today
    private int timeLimit; // time limit 
    private boolean allowed; // indicates if you are within the allowed playTime
    private boolean timeBlock; // indicates if there are time blocks enabled
    private LocalTime startBlock, endBlock; // start and end times of the time block 

    /**
     * Constructs a new Parent instance, initializing the play time and setting the time
     * limit to -1 (no limit). Also initializes the time block feature as disabled.
     */
    public Parent() {
        super();  // calls Player constructor to initialize inventory and score
        allowed = true;
        this.timeLimit = -1;  
        timeBlock = false;
    }

    /**
     * Sets a time limit for play time.
     * 
     * @param newLimit The new time limit in minutes. -1 for no time limit.
     */
    public void setTimeLimit(int newLimit){
        timeLimit = newLimit; 
    }
    
    /**
     * Returns the current time limit for play time.
     * 
     * @return The time limit in minutes. Returns -1 if no time limit is set.
     */
    public int getTimeLimit(){
        return timeLimit;
    }

    /**
     * Displays the player's statistics, including play time, time limit, score, and inventory.
     * If a time limit is set, it will be displayed, otherwise "Time Limit: None" will be shown.
     * The player's current play time, score, and inventory items are also displayed.
     */
    public void displayStats(){ 
        System.out.println("Play Time: " + playTime + " minutes");
        if (timeLimit == -1) {
        System.out.println("Time Limit: None");
            } 
        else 
        {
            System.out.println("Time Limit: " + timeLimit + " minutes");
        }
        System.out.println("Score: " + getScore());
        viewInventory();  // show the player's inventory
    }
    
    /**
     * Revives the given pet, resetting its state and vital statistics to their initial values.
     * The pet's health, energy, happiness, fullness, and other vital stats will be reset to 100.
     * 
     * @param pet The pet object to be revived.
     */
    public void revive(Pet pet){
        pet.revive(); // calling a function that changes the pet state and resets all the statistics to 100
        System.out.println("Pet has been revived!");
    }
    
    /**
     * Increases the play time by the specified number of minutes.
     * 
     * @param minutes The number of minutes to add to the play time.
     */
    public void increasePlayTime(int minutes) {
        this.playTime += minutes;
    }

    /**
     * Returns the current play time in minutes.
     * 
     * @return The total play time in minutes.
     */
    public int getPlayTime() {
        return playTime;
    }
    
    /**
     * Checks if the player is allowed to play based on the current time block.
     * If time blocks are enabled, it compares the current time with the start and end time of the block.
     * 
     * @return true if the player is allowed to play within the time block; false otherwise.
     */
    public boolean checkTimeBlock(){
        if(timeBlock){
            LocalTime now = LocalTime.now();
            allowed = !now.isBefore(startBlock) && !now.isAfter(endBlock);
        }
        return allowed;
    }

    /**
    * Checks if the player is allowed to continue playing based on the time block and time limit.
    * If time blocks are enabled, it first checks if the current time is within the allowed time block.
    * Then, it checks if the provided play time is less than the set time limit (if any).
    * 
    * @param time The amount of time the player has played, in minutes.
    * @return true if the player is allowed to continue playing; false if the time block is not allowed
    *         or the time exceeds the time limit.
    */
    public boolean checkPlayTime(double time){
        allowed = checkTimeBlock();
        if(!allowed) return false;
        else if(timeLimit == -1 || time < timeLimit) return true; 
        else return false;
    }

    /**
     * Toggles the time block feature on or off. When enabled, the player can only play during the specified
     * start and end times, otherwise, the player can play freely.
     */
    public void toggleBlocks() {
        timeBlock = !timeBlock; // Switch between enabling and disabling time blocks
    }

    /**
     * Returns whether the time block feature is currently enabled.
     * 
     * @return true if time blocks are enabled; false otherwise.
     */
    public boolean blocksEnabled() {
        return timeBlock;
    }

    /**
     * Sets the time block by specifying a start time and an end time during which the player is allowed to play.
     * 
     * @param start The start time of the time block.
     * @param end The end time of the time block.
     */
    public void setBlock(LocalTime start, LocalTime end) {
        startBlock = start;
        endBlock = end;
    }

    /**
     * Returns the start time of the current time block.
     * 
     * @return The start time of the time block.
     */
    public LocalTime getStart() {
        return startBlock;
    }

    /**
     * Returns the end time of the current time block.
     * 
     * @return The end time of the time block.
     */
    public LocalTime getEnd() {
        return endBlock;
    }
}
