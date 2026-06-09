package DigiPets;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class SaveProfileTest {

    @Test
    void testSetAndGetPet() {
        SaveProfile profile = new SaveProfile();
        Pet pet = new Pet("Buddy", 3);
        profile.setPet(pet);
        assertEquals(pet, profile.getPet());
    }

    @Test
    void testSetAndGetPlayer() {
        SaveProfile profile = new SaveProfile();
        Player player = new Player();
        profile.setPlayer(player);
        assertEquals(player, profile.getPlayer());
    }

    @Test
    void testSetAndGetParent() {
        SaveProfile profile = new SaveProfile();
        Parent parent = new Parent();
        profile.setParent(parent);
        assertEquals(parent, profile.getParent());
    }
}

