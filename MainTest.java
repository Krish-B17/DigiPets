package DigiPets;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    @BeforeEach
    void reset() {
    }

    @Test
    void testNewGame() {
        Main.newGame(3, "Fido"); 
        Pet p = Main.getPet();
        Parent parent = (Parent) Main.getParent();
        assertNotNull(p);
        assertNotNull(parent);
        assertEquals("Fido", p.getName());
        // Check that default items were added to parent's inventory
        assertFalse(Main.getFood().isEmpty(), "Should have some default food items");
        assertFalse(Main.getGift().isEmpty(), "Should have some default gift items");
    }

    @Test
    void testFeedPet() {
        Main.newGame(1, "Fluffy");
        Item carrot = new Item("Carrot", true, 8);
        int oldHealth = Main.getPet().getHealth();
        Main.feedPet(carrot);

        // Pet's health should go up
        assertTrue(Main.getPet().getHealth() > oldHealth);

        // Inventory should have decreased by 1
        assertEquals(4, Main.getParent().getInventory().getQuantity(carrot), 
            "Should have 4 carrots left after feeding 1");
    }

    @Test
    void testSaveAndLoadGame() {
        Main.newGame(2, "George");
        Main.saveGame(2);          
        Main.loadGame(2);
        Pet loaded = Main.getPet();
        assertEquals("George", loaded.getName());
        assertEquals(2, loaded.getType());
    }
    
    @Test
    void testGiveGift() {
        Main.newGame(3, "Rex");
        Item squeaky = new Item("Squeaky Toy", false, 10);

        int oldHappiness = Main.getPet().getHappiness();
        int oldQuantity = Main.getParent().getInventory().getQuantity(squeaky);

        Main.giveGift(squeaky);

        // Happiness should increase
        assertTrue(Main.getPet().getHappiness() > oldHappiness);

        // Inventory count should decrease by 1
        assertEquals(oldQuantity - 1, Main.getParent().getInventory().getQuantity(squeaky));
    }
    @Test
    void testGetPetStats() {
        Main.newGame(2, "Chippy");
        String stats = Main.getPetStats();

        assertTrue(stats.contains("Chippy"));
        assertTrue(stats.contains("Health:"));
        assertTrue(stats.contains("Fullness:"));
        assertTrue(stats.contains("Happiness:"));
        assertTrue(stats.contains("Energy:"));
    }

}

