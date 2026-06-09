package DigiPets;


/**
 * Interface for managing actions and commands that can be performed on a pet.
 * These actions affect the pet's vital statistics such as health, happiness, energy, and hunger.
 */
public interface Commands {

    /**
     * Puts the pet to bed, fully restoring energy, health, and affection points.
     * Potentially reduces hunger points as well. 
     * The pet becomes inactive until it is fully rested.
     */
    void toBed();

    /**
     * Feeds the pet using an item.
     * Increases the pet's fullness and affection, and may increase happiness and energy.
     * Overfeeding may make the pet sick, reducing affection and happiness.
     * 
     * @param item The food item used to feed the pet.
     */
    void feed(Item item);

    /**
     * Gives a gift to the pet.
     * Increases the pet's happiness and affection. The effect may vary depending on the item type.
     * 
     * @param item The gift item to give to the pet.
     */
    void gift(Item item);

    /**
     * Takes the pet to the vet for treatment.
     * Heals the pet and handles any illness the pet may have.
     * Typically, there is a cooldown period after usage.
     */
    void vet();

    /**
     * Allows the pet to play, boosting happiness and affection points.
     * Overplaying the pet may lead to fatigue or even injury.
     */
    boolean play();

    /**
     * Exercises the pet to improve its health. 
     * This decreases the pet's energy and fullness but increases health.
     * Excessive exercise may cause injury or affect affection points.
     */
    void exercise();

    /**
     * Checks if the pet is sick.
     * 
     * @return true if the pet is sick, false otherwise.
     */
    boolean isSick();

    /**
     * Checks if the pet is dead.
     * 
     * @return true if the pet is dead, false otherwise.
     */
    boolean isDead();

    /**
     * Checks if the pet is hungry.
     * 
     * @return true if the pet is hungry, false otherwise.
     */
    boolean isHungry();

    /**
     * Checks if the pet is currently sleeping.
     * 
     * @return true if the pet is sleeping, false otherwise.
     */
    boolean isSleeping();

    /**
     * Updates the pet's state based on its current vital statistics.
     * This method can be called after an action is performed to keep the pet's state accurate.
     */
    void UpdateState();
}
