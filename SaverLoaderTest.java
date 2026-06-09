package DigiPets;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;

public class SaverLoaderTest {

    private static final int TEST_SLOT = 4;
    private String filePath;

    @BeforeEach
    void setUp() {
        // Construct the path that SaverLoader will use: "saves/slot4.json"
        filePath = "saves/slot" + TEST_SLOT + ".json";
        // Cleanup any existing file from prior tests
        File f = new File(filePath);
        if (f.exists()) {
            f.delete();
        }
    }

    @AfterEach
    void tearDown() {
        File f = new File(filePath);
        if (f.exists()) {
            f.delete();
        }
    }

    @Test
    void testSaveAndLoadSlot() {
        // Create a profile
        SaveProfile profile = new SaveProfile();
        Pet pet = new Pet("Testy", 2);
        Player player = new Player();
        profile.setPet(pet);
        profile.setPlayer(player);

        // Save to slot
        SaverLoader.saveToSlot(TEST_SLOT, profile);
        assertTrue(new File(filePath).exists(), "File should be created after save");

        // Load from slot
        SaveProfile loadedProfile = SaverLoader.loadFromSlot(TEST_SLOT);
        assertNotNull(loadedProfile, "Loaded profile should not be null");
        assertEquals("Testy", loadedProfile.getPet().getName());
        // Score is 0 by default
        assertEquals(0, loadedProfile.getPet().getScore());
    }

    @Test
    void testLoadNonExistentSlot() {
        // We already deleted the file in setUp, so the slot is empty
        SaveProfile loadedProfile = SaverLoader.loadFromSlot(TEST_SLOT);
        assertNull(loadedProfile, 
            "Should return null since there's no saved data in that slot");
    }

    @Test
    void testSlotExists() {
        // At first, it should not exist
        assertFalse(SaverLoader.slotExists(TEST_SLOT));
        // Write an empty file to simulate a save
        SaverLoader.saveToSlot(TEST_SLOT, new SaveProfile());
        assertTrue(SaverLoader.slotExists(TEST_SLOT));
    }
}

