import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;

/**
 * The SaverLoader class provides functionality for saving and loading game profiles
 * to and from JSON files. It supports multiple save slots and ensures that the saved
 * data is properly serialized and deserialized using Jackson's ObjectMapper.
 */
public class SaverLoader {

    private static final int MAX_SLOTS = 4; // Maximum number of save slots
    private static final String SAVE_DIR = "saves/"; // Directory where save files are stored
    private static final String FILE_PREFIX = "slot"; // Prefix for save file names
    private static final String FILE_SUFFIX = ".json"; // Suffix for save file names

    private static final ObjectMapper MAPPER = new ObjectMapper(); // Jackson ObjectMapper for JSON serialization

    static {
        // Ensure the save directory exists
        File dir = new File(SAVE_DIR);
        if (!dir.exists()) {
            dir.mkdirs();
        }
    }

    /**
     * Saves a game profile to a specific save slot.
     * 
     * @param slotNumber The slot number (1 to 4) where the profile will be saved.
     * @param profile The SaveProfile object that contains the game data to be saved.
     */
    public static void saveToSlot(int slotNumber, SaveProfile profile) {
        if (slotNumber < 1 || slotNumber > MAX_SLOTS) {
            System.out.println("Error: Invalid save slot. Please use a slot between 1 and " + MAX_SLOTS + ".");
            return;
        }

        String filePath = SAVE_DIR + FILE_PREFIX + slotNumber + FILE_SUFFIX;
        File targetFile = new File(filePath);

        try {
            MAPPER.writerWithDefaultPrettyPrinter().writeValue(targetFile, profile);
            System.out.println("successful in slot " + slotNumber + ".");
        } catch (IOException e) {
            System.out.println("Save failed: " + e.getMessage());
        }
    }

    /**
     * Loads a game profile from a specific save slot.
     * 
     * @param slotNumber The slot number (1 to 4) from which to load the profile.
     * @return The loaded SaveProfile object, or null if loading failed.
     */
    public static SaveProfile loadFromSlot(int slotNumber) {
        if (slotNumber < 1 || slotNumber > MAX_SLOTS) {
            System.out.println("Error: Invalid load slot. Please use a slot between 1 and " + MAX_SLOTS + ".");
            return null;
        }

        String filePath = SAVE_DIR + FILE_PREFIX + slotNumber + FILE_SUFFIX;
        File sourceFile = new File(filePath);

        if (!sourceFile.exists()) {
            System.out.println("No save data found in slot " + slotNumber + ". Starting fresh.");
            return null;
        }

        try {
            SaveProfile profile = MAPPER.readValue(sourceFile, SaveProfile.class);
            System.out.println("Successfully loaded data from slot " + slotNumber + ".");
            return profile;
        } catch (IOException e) {
            System.out.println("Load failed: " + e.getMessage());
            return null;
        }
    }

    /**
     * Checks if a save slot exists (i.e., if there is data saved in the slot).
     * 
     * @param slotNumber The slot number (1 to 4) to check for existing save data.
     * @return true if the slot exists and contains a save file, false otherwise.
     */
    public static boolean slotExists(int slotNumber) {
        String filePath = SAVE_DIR + FILE_PREFIX + slotNumber + FILE_SUFFIX;
        return new File(filePath).exists();
    }
}
