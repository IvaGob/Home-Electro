package UI;
import Containers.ExtensionCord;
import Containers.Room;
import UI.RoomDialog;
import electricAppliances.Appliance;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RoomDialogTest {

    @Test
    public void testCreateRoom_ValidInput() {
        Room room = RoomDialog.createRoom("Вітальня");
        assertNotNull(room);
        assertEquals("Вітальня", room.getName());
        assertEquals(0, room.countAppliances());
        assertEquals(0, room.getExtensions().size());
    }

    @Test
    public void testCreateRoom_EmptyName_ShouldThrow() {
        assertThrows(IllegalArgumentException.class, () -> {
            RoomDialog.createRoom("   ");
        });
    }

    @Test
    public void testCreateExtension_ValidInput() {
        Room parent = new Room("Кімната", new Appliance[0], new Room[0]);
        ExtensionCord ext = RoomDialog.createExtension("Подовжувач", true, parent);

        assertNotNull(ext);
        assertEquals("Подовжувач", ext.getName());
        assertTrue(ext.checkIsOn());

        // Перевірка, що додано до extensions
        Room[] extensions = parent.getExtensions().toArray(new Room[0]);
        assertEquals(1, extensions.length);
        assertEquals(ext, extensions[0]);
    }

    @Test
    public void testCreateExtension_NullParent_ShouldThrow() {
        assertThrows(IllegalArgumentException.class, () -> {
            RoomDialog.createExtension("БезБатька", true, null);
        });
    }

    @Test
    public void testCreateExtension_EmptyName_ShouldThrow() {
        Room parent = new Room("Кімната", new Appliance[0], new Room[0]);
        assertThrows(IllegalArgumentException.class, () -> {
            RoomDialog.createExtension(" ", false, parent);
        });
    }
}
