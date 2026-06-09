package DigiPets;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class InventoryTest {

    private Inventory inventory;
    private Item apple;   // food
    private Item squeaky; // gift

    @BeforeEach
    void setUp() {
        inventory = new Inventory();
        apple = new Item("Apple", true, 10);  
        squeaky = new Item("Squeaky Toy", false, 15);
    }

    @Test
    void testAddFoodItem() {
        inventory.addItem(apple, 5);
        assertEquals(5, inventory.getQuantity(apple));
    }

    @Test
    void testAddGiftItem() {
        inventory.addItem(squeaky, 3);
        assertEquals(3, inventory.getQuantity(squeaky));
    }

    @Test
    void testRemoveItem() {
        inventory.addItem(apple, 5);
        inventory.removeItem(apple, 2);
        assertEquals(3, inventory.getQuantity(apple));
    }

    @Test
    void testRemoveItemBeyondQuantity() {
        inventory.addItem(apple, 5);
        inventory.removeItem(apple, 6); 
        assertEquals(-1, inventory.getQuantity(apple), 
            "If remove is not handled, quantity might go negative. Verify your code logic!");
    }

    @Test
    void testGetQuantityForNonExistentItem() {
        assertThrows(NullPointerException.class, () -> inventory.getQuantity(apple));
    }
    
    @Test
    void testGetQuantityAfterAddThenRemove() {
        inventory.addItem(squeaky, 4);
        inventory.removeItem(squeaky, 2);
        assertEquals(2, inventory.getQuantity(squeaky));
    }

    @Test
    void testAddOverwritesPreviousQuantity() {
        inventory.addItem(apple, 4);
        inventory.addItem(apple, 2);
        assertEquals(2, inventory.getQuantity(apple), "addItem should overwrite, not increment");
    }

    @Test
    void testRemoveMoreThanAvailable() {
        inventory.addItem(squeaky, 3);
        inventory.removeItem(squeaky, 5);
        assertEquals(-2, inventory.getQuantity(squeaky), "Should reflect underflow without error handling");
    }

    @Test
    void testGetQuantityForNonExistentItemExplicit() {
        Item banana = new Item("Banana", true, 5);
        assertThrows(NullPointerException.class, () -> inventory.getQuantity(banana));
    }

    @Test
    void testRemoveItemThatWasNeverAdded() {
        Item ball = new Item("Ball", false, 5);
        assertThrows(NullPointerException.class, () -> inventory.removeItem(ball, 1));
    }

    @Test
    void testGetFoodItemMap() {
        inventory.addItem(apple, 7);
        assertTrue(inventory.getFoodItem().containsKey("Apple"));
        assertEquals(7, inventory.getFoodItem().get("Apple"));
    }

    @Test
    void testGetGiftItemMap() {
        inventory.addItem(squeaky, 2);
        assertTrue(inventory.getGiftItem().containsKey("Squeaky Toy"));
        assertEquals(2, inventory.getGiftItem().get("Squeaky Toy"));
    }

    @Test
    void testViewInventoryDoesNotThrow() {
        inventory.addItem(apple, 1);
        inventory.addItem(squeaky, 1);
        assertDoesNotThrow(() -> inventory.viewInventory());
    }

}

