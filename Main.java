import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Duration;
import java.util.HashMap;
import java.util.Random;

/**
 * Main class for controlling the backend of the DigiPets game
 * Contains methods to interact with the Pet and Parent objects
 */
public class Main {
    private static Pet currPet; // The pet currently being played with
    private static Parent currParent; // The parent or player controlling the game
    private static SaveProfile currProfile; // The profile being saved or loaded
    private static Instant lastCheck; // Variable to store when the time was compared to the limit
    private static long totalPlayDuration; // Total play time in minutes
    private static double playTimeToday; // total play time today in minutes
    private static int numSessions; // total number of game sessions

    /**
     * This method starts a new game by creating a new Pet and Parent, and adding items to the Parent's inventory
     * The pet options are Dog (3), Monkey (2), and Bunny (1)
     * @param petType  type of pet chosen by the user (1 = Bunny, 2 = Monkey, 3 = Dog)
     * @param petName  name given to the pet by the user
     */
    public static void newGame(int petType, String petName) {
        currPet = new Pet(petName, petType); // Creates a new pet with user's input of name and type
        currParent = new Parent(); // Creates a new parent or player
        currProfile = new SaveProfile(); // Creates a new profile to save the game session

        // Link the pet and parent to the save profile
        currProfile.setPet(currPet);
        currProfile.setPlayer(currParent);

        // Add the three food options to the inventory, calling on Item class (name, isFood, wellnessValue ): 
        currParent.getInventory().addItem(new Item("Apple", true, 10), 5); // giving 5 apples (food item), with a higher happiness boosting value of 10. 
        currParent.getInventory().addItem(new Item("Carrot", true, 8), 5); 
        currParent.getInventory().addItem(new Item("Cheese", true, 12), 5); 

        // Add the three gift options to the inventory
        currParent.getInventory().addItem(new Item("Stick", false, 5), 3); // gifting 3 sticks (not food item), with a lower happiness boosting value of 5. 
        currParent.getInventory().addItem(new Item("Squeaky Toy", false, 10), 3); 
        currParent.getInventory().addItem(new Item("Ball", false, 15), 3); 

        System.out.println("New game started with a pet: " + petType + " named: " + petName);
    }

    /**
     * Loads a previously saved game from a given slot number
     * Updates the current pet, parent, and save profile with loaded values
     * @param slotNum the save slot to load the game from
     */
    public static void loadGame(int slotNum) {
        SaveProfile profile = (SaveProfile) SaverLoader.loadFromSlot(slotNum); // Cast returned Object to SaveProfile since SaverLoader returns a generic Object

        if (profile != null) {
            currPet = profile.getPet(); // load saved pet
            currParent = (Parent) profile.getPlayer(); // load saved parent and cast it
            currProfile = profile; // update current profile with the loaded one
            System.out.println("Game loaded from slot " + slotNum);
        } else {
            System.out.println("No saved game found in slot " + slotNum);
        }
    }

    /**
     * Feeds the given item to the pet, increasing its health and score.
     * Removes one unit of the item from the parent's inventory after feeding the pet.
     * 
     * @param item The item to be fed to the pet. It must be a food item.
     */
    public static void feedPet(Item item) {
        currPet.feed(item); // Feed the pet the item
        currParent.getInventory().removeItem(item, 1); // Remove item from inventory
    }

    /**
     * Gives the given item to the pet as a gift, increasing its happiness and score.
     * Removes one unit of the item from the parent's inventory after giving the pet the gift.
     * 
     * @param item The item to be given as a gift to the pet. It must not be a food item.
     */
    public static void giveGift(Item item) {
        currPet.gift(item); // Gift the item to the pet
        currParent.getInventory().removeItem(item, 1); // Remove the item from inventory
    }

    /**
     * Plays with the pet, increasing its happiness and decreasing its energy.
     * It may also result in the pet getting injured.
     */
    public static void playingWithPet() {
        currPet.play(); // Play with the pet
    }

    /**
     * Exercises the pet, improving its health and fullness while decreasing its energy.
     */
    public static void exercisePet() {
        currPet.exercise(); // Exercise the pet
    }

    /**
     * Puts the pet to sleep, resetting its energy and reducing its fullness.
     * The pet sleeps until it is woken up, restoring its energy to full.
     */
    public static void petSleeps() {
        currPet.toBed(); // Put the pet to bed
    }

    /**
     * Takes the pet to the vet, curing any sickness and restoring some of its health.
     */
    public static void petToVet() {
        currPet.vet(); // Take the pet to the vet
    }

    /**
     * Saves the current player's profile to a specified slot.
     * The profile is stored using the SaverLoader utility class.
     * 
     * @param slotNumber The slot number where the profile will be saved. 
     */
    public static void saveGame(int slotNumber) {
        SaverLoader.saveToSlot(slotNumber, currProfile); 
        System.out.println("Game saved in slot " + slotNumber);
    }

    /**
     * Retrieves the current stats of the pet, including health, fullness, happiness, and energy.
     * These stats are formatted as a string and returned to the caller for display.
     * 
     * @return A string containing the pet's name and its current vital stats (Health, Fullness, Happiness, and Energy).
     */
    public static String getPetStats() {
        return "Pet: " + currPet.getName() + " | Health: " + currPet.getHealth() + " | Fullness: " + currPet.getFullness() +
            " | Happiness: " + currPet.getHappiness() + " | Energy: " + currPet.getEnergy();
    }

    /**
     * Retrieves the total play time in hours based on the parent's play time.
     * 
     * @return The total play time in hours (rounded down).
     */
    public static int getPlayTimeHr() {
        return currParent.getPlayTime() / 60; // Dividing play time by 60 to get hours
    }

    /**
     * Retrieves the remaining play time in minutes based on the parent's play time.
     * 
     * @return The remaining play time in minutes.
     */
    public static int getPlayTimeMin() {
        return currParent.getPlayTime() % 60; // Remainder of the division gives minutes
    }

    /**
     * Retrieves the current pet object.
     * 
     * @return The current pet object.
     */
    public static Pet getPet() {
        return currPet; // Returns the current pet
    }

    /**
     * Retrieves the current parent object.
     * 
     * @return The current parent object.
     */
    public static Parent getParent() {
        return currParent; // Returns the current parent
    }

    /**
     * Retrieves the number of play sessions that have occurred.
     * 
     * @return The total number of play sessions.
     */
    public static int getNumSessions() {
        return numSessions; // Returns the number of sessions
    }

    /**
     * Retrieves the average play time per session based on total play time and the number of sessions.
     * 
     * @return The average play time per session (in minutes).
     */
    public static long getAveragePlayTime() {
        return totalPlayDuration / numSessions; // Returns the average play time per session
    }

    /**
     * Returns the current SaveProfile object
     * Necessary for saving the game from other classes like Player.java
     * @return The current SaveProfile
     */
    public static SaveProfile getCurrProfile() {
        return currProfile;
    }

    // To print items/inventory to console - does not display inventory in our GUI though
    public static void viewInventory() {
        currParent.viewInventory();
    }

    /**
     * Gets all food items currently in the inventory
     * @return HashMap of all food items and their quantities
     */
    public static HashMap<String, Integer> getFood() {
        return currParent.getInventory().getFoodItem();
    }

    /**
     * Gets all gift items currently in the inventory
     * @return HashMap of all gift items and their quantities
     */
    public static HashMap<String, Integer> getGift() {
        return currParent.getInventory().getGiftItem();
    }

    /**
     * Initializes the play time statistics from a file and checks if time blocks are enabled.
     * This method reads the playtime information from a file, including total play time, today's play time,
     * the date the game was last played, the number of sessions, and whether time blocks are enabled.
     * It also updates the current time block settings if applicable.
     * 
     * The file `PlayTime.txt` is expected to have the following structure:
     * 1. Total play time (in minutes or seconds)
     * 2. Today's play time (in minutes or seconds)
     * 3. The last date the game was played (in ISO format, YYYY-MM-DD)
     * 4. The number of play sessions
     * 5. An integer (0 or 1) indicating whether play blocks are enabled
     * 6. The start time of the first time block (in HH:MM format, if time blocks are enabled)
     * 7. The end time of the second time block (in HH:MM format, if time blocks are enabled)
     * 
     * If the date of the last play session does not match the current date, today's play time is reset to 0.
     * If time blocks are enabled, the start and end times are parsed and set for the parent.
     * 
     * @return A boolean indicating if the current time block settings allow playing. If time blocks are enabled, 
     *         it returns whether the current time falls within the allowed block, otherwise returns true.
     */
    public static boolean startTime() {
        try {
            String filePath = "PlayTime.txt"; // Make sure the file name is consistent
            BufferedReader reader = new BufferedReader(new FileReader(filePath));

            totalPlayDuration = Long.parseLong(reader.readLine().trim());
            playTimeToday = Double.parseDouble(reader.readLine().trim());
            LocalDate lastPlayed = LocalDate.parse(reader.readLine().trim());
            lastCheck = Instant.now(); // Save current timestamp
            LocalDate today = LocalDate.now();
            if (!today.equals(lastPlayed)) playTimeToday = 0;
            numSessions = Integer.parseInt(reader.readLine().trim()) + 1;

            int blocksEnabled = Integer.parseInt(reader.readLine().trim());

            if (blocksEnabled == 1) {
                LocalTime blockStart = LocalTime.parse(reader.readLine());
                LocalTime blockEnd = LocalTime.parse(reader.readLine());

                // Check if currParent exists before setting time blocks
                if (currParent != null) {
                    currParent.setBlock(blockStart, blockEnd);
                    reader.close();
                    return currParent.checkTimeBlock();
                }
            }

            reader.close();

        } catch (IOException e) {
            totalPlayDuration = 0;
            playTimeToday = 0;
            numSessions = 1;
        }

        // If no parent exists, we can't check time blocks — but don't block launch
        return true;
    }


    // this has to constantly be called throughout the code to check if the player goes over time, returns false if not allowed to play
    // can call this function again at the end to update all time playtime and then in one of the closing methods we can update all time play time
    public static boolean calculateTime() {
        if (currParent == null) {
            System.out.println("Timer running — but no game started yet.");
            return true;
        }

        if (lastCheck == null) {
            lastCheck = Instant.now();
            System.out.println("lastCheck was null — initialized now.");
            return true;
        }

        Instant current = Instant.now();
        long timeSec = Duration.between(lastCheck, current).getSeconds();
        lastCheck = Instant.now();

        playTimeToday += timeSec / 60.0;           // track decimal minutes (e.g., 0.08)
        totalPlayDuration += timeSec / 60.0;

        System.out.printf("Time updated: +%d sec | Today: %.2f min%n", timeSec, playTimeToday);
        return currParent.checkPlayTime(playTimeToday);
    }

    /**
     * Updates the total play time data by writing the current play time information to a file.
     * 
     * This method saves the following data to a file:
     * - Total play time across all sessions
     * - Play time for the current day
     * - The date the game was last played
     * - The number of sessions played
     * - Whether playtime blocks are enabled, and if so, the start and end times for the blocks
     * 
     * The information is saved to a file named "Playtime.txt", which helps keep the play time data saved
     * across game sessions. If an error occurs during the writing process, an error message is displayed.
     * 
     * @see #totalPlayDuration
     * @see #playTimeToday
     * @see #numSessions
     * @see Parent#blocksEnabled()
     * @see Parent#getStart()
     * @see Parent#getEnd()
     */
    public static void updateTotalTime(){
        String filePath = "PlayTime.txt";
        try{
            BufferedWriter writer = new BufferedWriter(new FileWriter(filePath));
            writer.write(Long.toString(totalPlayDuration));
            writer.newLine();
            writer.write(Double.toString(playTimeToday));
            writer.newLine();
            writer.write(LocalDate.now().toString());
            writer.newLine();
            writer.write(Integer.toString(numSessions));
            writer.newLine();
            if(currParent.blocksEnabled()){
                writer.write("1");
                writer.newLine();
                writer.write(currParent.getStart().toString());
                writer.newLine();
                writer.write(currParent.getEnd().toString());
            }
            else{
                writer.write("0");
            }
            writer.newLine();
            writer.close();
        }
        catch(IOException e){
            System.out.println("Error writing to file");
        }
    }

    /**
     * Resets the total play time and number of sessions to their initial values.
     * 
     * This method is used to reset totalPlayDuration and numsessions. 
     */
    public static void resetAll(){
        totalPlayDuration = 0;
        numSessions = 1;
    }

    /**
     * Replenishes the player's inventory by randomly adding a new item (either food or gift).
     * 
     * The method randomly selects between food items or gift items and creates one of them.
     * The selected item is added to the player's inventory in the current profile. The item is added with a quantity of 1.
     * 
     * This method simulates the process of replenishing the player's inventory at random intervals or in response to certain events in the game.
     */
    public static void replenishInventory(){
        Random rand = new Random();
        int type = rand.nextInt(3); // generating a random number to decide which item is added to the inventory
        Item item;
        // generating a random number to decide whether the user gets a food or gift item
        if(rand.nextInt(2) == 0){
            type = rand.nextInt(3);
            switch (type) {
                case 0:
                    item = new Item("Apple", true, 10);
                    break;
            
                case 1:
                    item = new Item("Carrot", true, 8);
                    break;

                default:
                    item = new Item("Cheese", true, 12);
                    break;
            }
        }
        else{
            type = rand.nextInt(3);
            switch (type) {
                case 0:
                    item = new Item("Stick", false, 5);
                    break;
            
                case 1:
                    item = new Item("Squeaky Toy", false, 10);
                    break;

                default:
                    item = new Item("Ball", false, 15);
                    break;
            }
        }
        currProfile.getPlayer().addInventory(item, 1);
    }

    /**
     * Retrieves the timestamp of the last time the playtime was checked.
     * 
     * The method returns the Instant object that represents the last check timestamp.
     * This is useful for calculating the elapsed time between two points (e.g., to update the player's play time).
     * 
     * @return The Instant object representing the last check time.
     */
    public static Instant getLastCheck(){
        return lastCheck;
    }
}