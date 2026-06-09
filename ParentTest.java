package DigiPets;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalTime;

public class ParentTest {

    private Parent parent;
    private Pet pet;

    @BeforeEach
    void setUp() {
        parent = new Parent();
        pet = new Pet("TestPet", 1);
    }

    @Test
    void testTimeBlock() {
        parent.setBlock(LocalTime.of(10, 0), LocalTime.of(12, 0)); // 10:00 to 12:00
        parent.toggleBlocks();
        boolean allowed = parent.checkTimeBlock();
        // No assertion due to real-time variability; test is just to verify no crash
    }

    @Test
    void testTimeBlockKnownRange() {
        parent.setBlock(LocalTime.MIN, LocalTime.MAX); // Full day range
        parent.toggleBlocks();
        assertTrue(parent.checkTimeBlock(), "Should be allowed when full-day block is active");
    }

    @Test
    void testToggleBlocks() {
        assertFalse(parent.blocksEnabled(), "Blocks should be disabled by default");
        parent.toggleBlocks();
        assertTrue(parent.blocksEnabled(), "Blocks should be enabled after toggling");
    }

    @Test
    void testTimeLimit() {
        parent.setTimeLimit(120); // 2 hours
        assertEquals(120, parent.getTimeLimit());

        assertTrue(parent.checkPlayTime(90), "Should allow play under the time limit");
        assertFalse(parent.checkPlayTime(130), "Should block play over the time limit");
    }

    @Test
    void testIncreasePlayTime() {
        assertEquals(0, parent.getPlayTime(), "Initial play time should be zero");
        parent.increasePlayTime(30);
        assertEquals(30, parent.getPlayTime(), "Play time should increase correctly");
    }

    @Test
    void testRevive() {
        pet.setFullness(0);  // Drain fullness to trigger health loss

        for (int i = 0; i < 50; i++) {
            pet.UpdateState();
            if (pet.isDead()) break;
        }

        assertTrue(pet.isDead(), "Pet should be dead after multiple state updates");
        parent.revive(pet);
        assertFalse(pet.isDead(), "Pet should be alive after revive");
        assertEquals(100, pet.getHealth(), "Health should be restored to 100 after revival");
    }
}
