/**
 * Item class storing informations of inventory items.
 * This class contains getter methods for its instance variables and a constructor to set the variables
 */
public class Item {
    private Boolean food; // if the item is a food item
    private int wellnessValue; // the health/happiness value associated with item
    private String name; // name of item

    /**
     * Constructor to initialize instance variables based on passed parameters 
     * 
     * @param name name of the item
     * @param food boolean indicating whether or not the item is a food item 
     * @param wellnessValue the amount the health or happiness value will increase because of the item
     */
    public Item(String name, Boolean food, int wellnessValue){ 
        // setting given values to private instance variables
        this.name = name; 
        this.food = food;
        this.wellnessValue = wellnessValue;
    }
    
    /**
     * Returns whether the item is food or not.
     * 
     * @return true if the item is food, false otherwise.
     */
    public Boolean isFood() {
        return food;
    }

    /**
     * Returns the wellness value of the item.
     * 
     * @return The wellness value associated with the item.
     */
    public int getValue() {
        return wellnessValue;
    }

    /**
     * Returns the name of the item.
     * 
     * @return The name of the item.
     */
    public String getName() {
        return name;
    }
}