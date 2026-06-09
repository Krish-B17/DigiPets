package DigiPets;

import java.util.Random;

/**
 * The Pet class represents a pet with various attributes (energy, health, happiness, fullness, etc.)
 * and methods for interacting with the pet (feeding, gifting, playing, etc.).
 * The pet's state can change based on actions taken, such as playing or exercising.
 */
public class Pet implements Commands {

    /** The energy level of the pet (0-100). */
    private int energy;
    /** The health level of the pet (0-100). */
    private int health;
    /** The fullness level of the pet (0-100). */
    private int fullness;
    /** The happiness level of the pet (0-100). */
    private int happiness;
    /** The score associated with the pet (can increase or be reset). */
    private int score;
    /** The type of the pet (1 for bunny, 2 for monkey, 3 for dog). */
    private int type;

    /** Whether the pet is dead. */
    private boolean dead;
    /** Whether the pet is sleeping. */
    private boolean sleeping;
    /** Whether the pet is sick. */
    private boolean sick;
    /** Whether the pet is hungry. */
    private boolean hungry;
    /** Whether the pet is injured. */
    private boolean injured;
    /** Whether the pet is angry. */
    private boolean angry;

    /** The name of the pet. */
    private String petName;

    /** Holds the amount the vitals drop by, depending on pet type. */
    private int dropValue;

    /**
     * No-argument constructor needed for Jackson deserialization.
     * If you plan to deserialize from JSON, Jackson will call this constructor 
     * and then the public setters to populate the fields.
     */
    public Pet() {
        // For the Jackson Library to enable proper saving and loading.
    }

    /**
     * Constructs a new Pet with default values based on the pet's type.
     * 
     * @param name    The name of the pet.
     * @param petType The type of the pet (1 for bunny, 2 for monkey, 3 for dog).
     */
    public Pet(String name, int petType) {
        energy = 100;
        health = 100;
        happiness = 100;
        fullness = 100;
        score = 0;
        dead = false;
        sleeping = false;
        sick = false;
        hungry = false;
        injured = false;
        angry = false;
        petName = name;
        type = petType;
        //  type 1 is bunny
        if (type == 1) {
            dropValue = 5;
        }
        // type 2 is monkey
        else if (type == 2) {
            dropValue = 10;
        }
        // type 3 is dog
        else if (type == 3) {
            dropValue = 15;
        }
    }

    /**
     * Constructs a new Pet with the specified values for all attributes.
     * 
     * @param name      The name of the pet.
     * @param energy    The energy level of the pet.
     * @param health    The health level of the pet.
     * @param happiness The happiness level of the pet.
     * @param fullness  The fullness level of the pet.
     * @param score     The score associated with the pet.
     * @param type      The type of the pet (1 for bunny, 2 for monkey, 3 for dog).
     * @param dead      Whether the pet is dead.
     * @param sleeping  Whether the pet is sleeping.
     * @param sick      Whether the pet is sick.
     * @param hungry    Whether the pet is hungry.
     * @param injured   Whether the pet is injured.
     * @param angry     Whether the pet is angry.
     */
    public Pet(String name, int energy, int health, int happiness, int fullness, int score,
               int type, boolean dead, boolean sleeping, boolean sick, boolean hungry,
               boolean injured, boolean angry) {
        petName = name;
        this.energy = energy;
        this.health = health;
        this.happiness = happiness;
        this.fullness = fullness;
        this.dead = dead;
        this.sleeping = sleeping;
        this.sick = sick;
        this.hungry = hungry;
        this.injured = injured;
        this.angry = angry;
        this.score = score;
        this.type = type;
        // Set dropValue based on pet type
        if (type == 1) {
            dropValue = 5;  // bunny
        } else if (type == 2) {
            dropValue = 10; // monkey
        } else if (type == 3) {
            dropValue = 15; // dog
        }
    }


    /**
     * Sets the energy level of the pet.
     * 
     * @param energy The energy level to set.
     */
    public void setEnergy(int energy) {
        this.energy = energy;
    }

    /**
     * Sets the health level of the pet.
     * 
     * @param health The health level to set.
     */
    public void setHealth(int health) {
        this.health = health;
    }

    /**
     * Sets the fullness level of the pet.
     * 
     * @param fullness The fullness level to set.
     */
    public void setFullness(int fullness) {
        this.fullness = fullness;
    }

    /**
     * Sets the happiness level of the pet.
     * 
     * @param happiness The happiness level to set.
     */
    public void setHappiness(int happiness) {
        this.happiness = happiness;
    }

    /**
     * Sets the score associated with the pet.
     * 
     * @param score The score to set.
     */
    public void setScore(int score) {
        this.score = score;
    }

    /**
     * Sets the type of the pet (1 for bunny, 2 for monkey, 3 for dog)
     * and updates the dropValue accordingly.
     * 
     * @param type The type to set for the pet.
     */
    public void setType(int type) {
        this.type = type;
        // Update dropValue logic whenever type is set
        if (type == 1) {
            dropValue = 5;
        } else if (type == 2) {
            dropValue = 10;
        } else if (type == 3) {
            dropValue = 15;
        }
    }

    /**
     * Sets whether the pet is dead.
     * 
     * @param dead true if the pet is dead, false otherwise.
     */
    public void setDead(boolean dead) {
        this.dead = dead;
    }

    /**
     * Sets whether the pet is sleeping.
     * 
     * @param sleeping true if the pet is sleeping, false otherwise.
     */
    public void setSleeping(boolean sleeping) {
        this.sleeping = sleeping;
    }

    /**
     * Sets whether the pet is sick.
     * 
     * @param sick true if the pet is sick, false otherwise.
     */
    public void setSick(boolean sick) {
        this.sick = sick;
    }

    /**
     * Sets whether the pet is hungry.
     * 
     * @param hungry true if the pet is hungry, false otherwise.
     */
    public void setHungry(boolean hungry) {
        this.hungry = hungry;
    }

    /**
     * Sets whether the pet is injured.
     * 
     * @param injured true if the pet is injured, false otherwise.
     */
    public void setInjured(boolean injured) {
        this.injured = injured;
    }

    /**
     * Sets whether the pet is angry.
     * 
     * @param angry true if the pet is angry, false otherwise.
     */
    public void setAngry(boolean angry) {
        this.angry = angry;
    }

    /**
     * Sets the name of the pet.
     * 
     * @param petName The new name for the pet.
     */
    public void setName(String petName) {
        this.petName = petName;
    }

    /**
     * Puts the pet to bed, restoring its energy to 100 and
     * reducing fullness by dropValue * 2. The pet then exits the sleeping state.
     */
    public void toBed() {
        energy = 100;
        fullness -= dropValue * 2;
        sleeping = false;
    }

    /**
     * Feeds the pet with the specified item. If the item is food,
     * the pet's health is increased by the item's value, and the pet's
     * score is increased by 2. If the item is not food, an error message is printed.
     * 
     * @param item The item to feed the pet.
     */
    public void feed(Item item) {
        if (item.isFood()) {
            health += item.getValue();
            score += 2;
        } else {
            System.out.println("You cannot feed gifts");
        }
    }

    /**
     * Gifts an item to the pet. If the item is not food,
     * the pet's happiness increases by the item's value, and the pet's
     * score is increased by 2. If the item is food, an error message is printed.
     * 
     * @param item The item to gift to the pet.
     */
    public void gift(Item item) {
        if (!item.isFood()) {
            happiness += item.getValue();
            score += 2;
        } else {
            System.out.println("You cannot gift food");
        }
    }

    /**
     * Takes the pet to the vet, curing sickness and injury, and
     * increasing health by 20.
     */
    public void vet() {
        sick = false;
        injured = false;
        health += 20;
    }

    /**
     * Plays with the pet, increasing happiness by dropValue and
     * decreasing energy by dropValue. Has a small chance to injure the pet.
     * 
     * @return true if the pet gets injured during play, false otherwise.
     */
    public boolean play() {
        happiness += dropValue;
        energy -= dropValue;
        Random rand = new Random();
        int randNum = rand.nextInt(20);
        if (randNum == 7) injured = true;
        return injured;
    }

    /**
     * Exercises the pet, increasing health by dropValue, decreasing
     * energy and fullness by dropValue, and increasing score by 2.
     */
    public void exercise() {
        energy -= dropValue;
        health += dropValue;
        fullness -= dropValue;
        score += 2;
    }

    /**
     * Returns whether the pet is sick.
     * 
     * @return true if the pet is sick, false otherwise.
     */
    public boolean isSick() {
        return sick;
    }

    /**
     * Returns whether the pet is sleeping.
     * 
     * @return true if the pet is sleeping, false otherwise.
     */
    public boolean isSleeping() {
        return sleeping;
    }

    /**
     * Returns whether the pet is dead.
     * 
     * @return true if the pet is dead, false otherwise.
     */
    public boolean isDead() {
        return dead;
    }

    /**
     * Returns whether the pet is hungry.
     * 
     * @return true if the pet is hungry, false otherwise.
     */
    public boolean isHungry() {
        return hungry;
    }

    /**
     * Returns whether the pet is angry.
     * 
     * @return true if the pet is angry, false otherwise.
     */
    public boolean isAngry() {
        return angry;
    }

    /**
     * Returns the pet's current energy level.
     * 
     * @return The pet's energy level.
     */
    public int getEnergy() {
        return energy;
    }

    /**
     * Returns the pet's current health level.
     * 
     * @return The pet's health level.
     */
    public int getHealth() {
        return health;
    }

    /**
     * Returns the pet's current fullness level.
     * 
     * @return The pet's fullness level.
     */
    public int getFullness() {
        return fullness;
    }

    /**
     * Returns the pet's current happiness level.
     * 
     * @return The pet's happiness level.
     */
    public int getHappiness() {
        return happiness;
    }

    /**
     * Returns the name of the pet.
     * 
     * @return The pet's name.
     */
    public String getName() {
        return petName;
    }

    /**
     * Returns the pet's current score.
     * 
     * @return The pet's score.
     */
    public int getScore() {
        return score;
    }

    /**
     * Returns the pet's type (1 for bunny, 2 for monkey, 3 for dog).
     * 
     * @return The pet's type.
     */
    public int getType() {
        return type;
    }

    /**
     * Updates the pet's state by modifying its energy, fullness, and happiness.
     * If the pet is hungry, additional penalties apply to happiness and health.
     * If certain thresholds are reached, the pet may become sick, dead, sleeping, or angry.
     * Injured may also happen during {@link #play()}, but not from this method directly.
     */
    public void UpdateState() {
        energy -= 2;
        fullness -= 5;
        if (hungry) {
            happiness -= 10;
            health -= 10;
        } else {
            happiness -= 2;
        }
        if (health == 0) {
            dead = true;
            score = 0;
        } else {
            dead = false;
        }
        if (fullness <= 0) {
            hungry = true;
            score -= 2;
        } else {
            hungry = false;
        }
        if (health <= 35) {
            sick = true;
            score -= 10;
        } else {
            sick = false;
        }
        if (energy == 0) {
            sleeping = true;
            score -= 2;
            health -= 25;
        }
        if (happiness <= 0) {
            angry = true;
        } else if (angry && happiness < 50) {
            score -= 5;
        } else {
            angry = false;
        }
    }

    /**
     * Restores the pet's energy by a specified amount, up to a maximum of 100,
     * but only if the pet is sleeping and not dead.
     * 
     * @param amount The amount of energy to restore.
     */
    public void restoreEnergy(int amount) {
        if (!dead && sleeping) {
            energy = Math.min(100, energy + amount);
        }
    }

    /**
     * Revives the pet by setting default stats, clearing negative states, and resetting score.
     * Health, energy, happiness, and fullness are all restored to 100.
     */
    public void revive() {
        dead = false;
        health = 100;
        score = 0;
    }

    /**
     * Wakes the pet up from its sleeping state.
     */
    public void wakeUp() {
        sleeping = false;
    }

    /**
     * Returns whether the pet is injured. Note that the pet can only become
     * injured during {@link #play()} if a specific random event occurs.
     *
     * @return true if the pet is injured, false otherwise.
     */
    public boolean isInjured() {
        return injured;
    }
}
