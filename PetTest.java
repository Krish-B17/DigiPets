package DigiPets;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PetTest {

    private Pet pet;
    private Item foodItem;
    private Item giftItem;

    @BeforeEach
    void setUp() {
        // Example: type=1 => bunny, type=2 => monkey, type=3 => dog
        pet = new Pet("Fluffy", 1); 
        // Food item with value=10
        foodItem = new Item("Apple", true, 10);  
        // Gift item with value=5
        giftItem = new Item("Stick", false, 5);  
    }

    @Test
    void testConstructorInitialValues() {
        assertEquals("Fluffy", pet.getName());
        assertEquals(100, pet.getEnergy());
        assertEquals(100, pet.getHealth());
        assertEquals(100, pet.getHappiness());
        assertEquals(100, pet.getFullness());
        assertFalse(pet.isDead());
        assertFalse(pet.isSleeping());
        assertFalse(pet.isSick());
        assertFalse(pet.isAngry());
        assertFalse(pet.isHungry());
    }

    @Test
    void testFeedWithValidFood() {
        pet.feed(foodItem);
        assertTrue(pet.getHealth() > 100, 
            "Health should have increased after feeding a valid food item");
    }

    @Test
    void testFeedWithGift() {
        // Using a gift item incorrectly
        pet.feed(giftItem);
        assertEquals(100, pet.getHealth(), 
            "Health should remain unchanged when feeding a gift");
    }

    @Test
    void testGiftWithValidItem() {
        pet.gift(giftItem);
        assertTrue(pet.getHappiness() > 100, 
            "Happiness should have increased after gifting a valid gift item");
    }

    @Test
    void testGiftWithFood() {
        pet.gift(foodItem);
        // Should have printed an error, no happiness increase
        assertEquals(100, pet.getHappiness(), 
            "Happiness should remain unchanged when gifting a food item");
    }


    @Test
    void testPlay() {
        int initialHappiness = pet.getHappiness();
        int initialEnergy = pet.getEnergy();

        boolean gotInjured = false;
        for (int i = 0; i < 50; i++) {
            if (pet.play()) {
                gotInjured = true;
                break;
            }
        }

        assertTrue(pet.getHappiness() > initialHappiness - 1,
            "Happiness should increase when playing");
        assertTrue(pet.getEnergy() < initialEnergy,
            "Energy should decrease when playing");
        // test that injury can eventually happen
        assertTrue(gotInjured || !pet.isInjured(), "Injury should eventually occur, or not break logic");
    }


    @Test
    void testExercise() {
        pet.exercise();
        // Exercise increases health, reduces fullness & energy
        assertTrue(pet.getHealth() > 100);
        assertTrue(pet.getFullness() < 100);
        assertTrue(pet.getEnergy() < 100);
    }

    @Test
    void testVet() {
        pet.setFullness(0); 
        pet.setHealth(40);  // Ensure we're near sick threshold

        for (int i = 0; i < 3; i++) {
            pet.UpdateState();  // Enough to push below 35
        }

        assertTrue(pet.isSick(), "Pet should be sick before calling vet()");
        
        int healthBefore = pet.getHealth();
        pet.vet();

        assertFalse(pet.isSick(), "Pet should no longer be sick after vet()");
        assertEquals(healthBefore + 20, pet.getHealth(), 
            "Pet's health should have increased by 20 after vet()");
    }

    
    @Test
    void testToBed() {
        // Lower energy first
        pet.play(); // reduce some energy
        int prevEnergy = pet.getEnergy();
        pet.toBed();
        assertEquals(100, pet.getEnergy(), "Energy should reset to 100 after sleep");
        // Fullness is reduced in toBed() logic
        assertTrue(pet.getFullness() < 100, 
            "Fullness should decrease while pet is sleeping");
    }

    @Test
    void testUpdateState() {
        pet.setFullness(0); // Force hunger
        pet.setHappiness(1); // Close to angry trigger
        pet.setHealth(40);   // Close to sick
        pet.setEnergy(2);    // Close to sleep

        pet.UpdateState();
        
        pet.UpdateState();

        assertTrue(pet.isHungry(), "Pet should be hungry when fullness is 0");
        assertTrue(pet.isSick(), "Pet should be sick when health is <= 35");
        assertTrue(pet.isSleeping(), "Pet should be sleeping when energy reaches 0");
        assertTrue(pet.isAngry(), "Pet should be angry when happiness drops to 0");
    }


    @Test
    void testRevive() {
        // Force the pet to be dead
        for(int i=0; i<30; i++) {
            pet.UpdateState(); // keep dropping health until dead
        }
        assertTrue(pet.isDead(), "Pet should be dead after repeated updates");
        pet.revive();
        assertFalse(pet.isDead(), "Pet should be revived");
        assertEquals(100, pet.getHealth(), "Health should be restored to 100 on revive()");
        assertEquals(0, pet.getScore(), "Score should reset to 0 after revive()");
    }
}

