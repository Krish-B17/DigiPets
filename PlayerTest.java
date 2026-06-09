package DigiPets;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PlayerTest {

    private Player player;
    private Item apple;
    private Item squeaky;

    @BeforeEach
    void setUp() {
        player = new Player();
        apple = new Item("Apple", true, 10);  
        squeaky = new Item("Squeaky Toy", false, 15);
    }

    @Test
    void testAddInventory() {
        player.addInventory(apple, 5);
        assertEquals(5, player.getInventory().getQuantity(apple));
    }

    @Test
    void testRemoveInventory() {
        player.addInventory(apple, 5);
        player.removeInventory(apple, 2);
        assertEquals(3, player.getInventory().getQuantity(apple));
    }

    @Test
    void testRemoveInventoryNotEnough() {
        player.addInventory(squeaky, 3);
        // Attempt to remove more than existing
        player.removeInventory(squeaky, 5);
        assertEquals(3, player.getInventory().getQuantity(squeaky));
    }

    @Test
    void testScoreGetSet() {
        player.setScore(50);
        assertEquals(50, player.getScore());
    }
}

