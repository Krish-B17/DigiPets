import java.util.HashMap;
/**
 * The Inventory class manages two types of items: food and gifts.
 * It allows adding, removing, and retrieving quantities of items in the inventory.
 */
public class Inventory {
    private HashMap<String, Integer> food; // hashmap for food items.
    private HashMap<String, Integer> gifts; // hashmap for gift items.

    /**
     * Constructor to initialize the empty inventory with separate hashmaps.
     */
    public Inventory(){
        food = new HashMap<>();
        gifts = new HashMap<>();
    }

    /**
     * Method to add an item and its quantity to the hashmap.
     * The item is added to either the food or gifts category based on its type.
     * 
     * @param item the item to be added.
     * @param quantity the quantity of items to be added.
     */
    public void addItem(Item item, int quantity){
        if(item.isFood()){
            food.put(item.getName(), quantity); 
        }
        else{
            gifts.put(item.getName(), quantity); 
        }
    }

    /**
     * Removes a specified quantity of an item from the inventory. 
     * If the item is found, its quantity will be reduced accordingly.
     * 
     * @param item the item to be removed.
     * @param quantity the amount of the item to be removed.
     */
    public void removeItem(Item item, int quantity){
        int initialQuantity; 
        if(item.isFood()){
            initialQuantity = food.get(item.getName());
            food.replace(item.getName(), initialQuantity - quantity);
        }
        else{
            initialQuantity = gifts.get(item.getName());
            gifts.replace(item.getName(), initialQuantity - quantity);
        }
    }

    /**
     * Getter method for the quantity of a given item.
     * 
     * @param item the item whose quantity is being retrieved.
     * @return The quantity of the item in the inventory as an integer.
     */
    public int getQuantity(Item item){
        if(item.isFood()){
            return food.get(item.getName());
        }
        else return gifts.get(item.getName());
    }

    /**
     * Prints out the current contents of the inventory as an empty set. 
     */
    public void viewInventory(){
        System.out.println(food.entrySet());
        System.out.println(gifts.entrySet());
    }

    /**
     * Returns a HashMap of all food items and their respective quantities in the inventory.
     * 
     * @return A HashMap where the key is the food item name and the value is the quantity.
     */
    public HashMap<String, Integer> getFoodItem() {
        return food; 
    }

    /**
     * Returns a HashMap of all gift items and their respective quantities in the inventory.
     * 
     * @return A HashMap where the key is the gift item name and the value is the quantity.
     */
    public HashMap<String, Integer> getGiftItem() {
        return gifts; 
    }

}