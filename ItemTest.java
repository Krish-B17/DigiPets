package DigiPets;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ItemTest {

    @Test
    void testItemConstructorAndGetters() {
        Item item = new Item("Apple", true, 10);
        assertEquals("Apple", item.getName());
        assertTrue(item.isFood());
        assertEquals(10, item.getValue());
    }
}

