package DigiPets;

/**
 * Represents a profile that contains the object of both the player and their pet.
 * This class is used to save and load the player's and pet's state.
 */
public class SaveProfile {
    private Pet pet;      // The pet associated with the profile
    private Player player; // The player associated with the profile
    private Parent parent; // The parent associated with the profile

    /**
     * Default constructor for creating an empty save profile.
     */
    public SaveProfile() {}

    /**
     * Retrieves the pet associated with the save profile.
     * 
     * @return The pet object of the current save profile.
     */
    public Pet getPet() {
        return pet; // Returns the pet object
    }

    /**
     * Retrieves the player associated with the save profile.
     * 
     * @return The player object of the current save profile.
     */
    public Player getPlayer() {
        return player; // Returns the player object
    }
    /**
     * Retrieves the parent associated with the profile
     * @return The parent object of the current save profile
     */
    public Parent getParent() {
    	return parent; // Returns the parent object
    }

    /**
     * Sets the player object for the save profile.
     * 
     * @param play The player object to be set in the profile.
     */
    public void setPlayer(Player play) {
        player = play; // Sets the player object in the save profile
    }

    /**
     * Sets the parent object for the save profile
     * @param newP The parent object to be set in the profile
     */
    public void setParent(Parent newP) {
    	parent = newP;
    }
    /**
     * Sets the pet object for the save profile.
     * 
     * @param nPet The pet object to be set in the profile.
     */
    public void setPet(Pet nPet) {
        pet = nPet; // Sets the pet object in the save profile
    }
}
