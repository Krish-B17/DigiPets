/**
 * The Player class represents a player in the game.
 * It contains the player's inventory and score, and provides methods for managing items,
 * saving and loading the game, viewing the inventory, and exiting the game.
 */
public class Player {
    private Inventory inventory; 
    private int score;

    /**
     * Constructs a new Player with an empty inventory and an initial score of 0.
     */
    public Player() {
        inventory = new Inventory();
        score = 0;
    }

    /**
     * Adds an item to the player's inventory.
     * 
     * @param item The item to add to the inventory.
     * @param quantity The quantity of the item to add.
     */
    public void addInventory(Item item, int quantity) {
        inventory.addItem(item, quantity); 
        System.out.println(item.getName() + " added to inventory.");
    }

    /**
     * Removes a specified quantity of an item from the player's inventory.
     * If there are enough items in the inventory, the item will be removed, 
     * otherwise an error message is displayed.
     * 
     * @param item The item to remove from the inventory.
     * @param quantity The quantity of the item to remove.
     */
    public void removeInventory(Item item, int quantity) {
        int currQuantity = inventory.getQuantity(item);
        if (currQuantity >= quantity) {
            inventory.removeItem(item, quantity);
            System.out.println(item.getName() + " removed from inventory.");
        } else {
            System.out.println("Item not found in inventory.");
        } 
    }

    /**
     * Saves the current game to a specified save slot.
     * 
     * @param slotNum The slot number to save the game to.
     */
    public void saveGame(int slotNum) {
    if (SaverLoader.slotExists(slotNum)) {
        SaverLoader.saveToSlot(slotNum, Main.getCurrProfile()); // Save the current profile
        System.out.println("Game saved in slot " + slotNum);
        }
    }

    /**
     * Displays the current contents of the player's inventory.
     */
    public void viewInventory() {
        inventory.viewInventory();
    }

    /**
     * Exits the game by printing a message and terminating the program.
     */
    public void exitGame() {
        System.out.println("Exiting the game...");
        System.exit(0);
    }

    /**
     * Loads a game from the specified save slot.
     * If the save slot contains a valid game profile, it is loaded.
     * 
     * @param slotNum The slot number to load the game from.
     */
    public void loadGame(int slotNum) {
    SaveProfile profile = (SaveProfile) SaverLoader.loadFromSlot(slotNum); // cast to SaveProfile
    if (profile != null) {
        System.out.println("Game loaded from slot " + slotNum);
    } else {
        System.out.println("No saved game found in slot " + slotNum);
    }
}
    /**
     * Returns the player's current score.
     * 
     * @return The player's score.
     */
    public int getScore() {
        return score;
    }

    /**
     * Sets the player's score to the specified value.
     * 
     * @param score The new score to set.
     */
    public void setScore(int score) {
        this.score = score;
    }

    /**
     * Returns the player's inventory.
     * 
     * @return The player's inventory.
     */
    public Inventory getInventory() {
        return inventory;
    }
}
