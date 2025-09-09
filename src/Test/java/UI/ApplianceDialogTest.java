package UI;

import UI.ApplianceDialog;
import electricAppliances.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ApplianceDialogTest {

    @Test
    public void testCreateLampValidData() {
        Appliance appliance = ApplianceDialog.createAppliance("Світильник", 60, "Philips", true, ApplianceType.Lamp);
        assertTrue(appliance instanceof Lamp);
        assertEquals("Світильник", appliance.getName());
        assertEquals(60, appliance.calculateConsumption());
        assertEquals("Philips", appliance.getManufacturer());
        assertTrue(appliance.check_is_on());
    }

    @Test
    public void testCreateKettle() {
        Appliance appliance = ApplianceDialog.createAppliance("Чайник", 2000, "Bosch", false, ApplianceType.Kettle);
        assertTrue(appliance instanceof Kettle);
    }

    @Test
    public void testCreateWithEmptyNameShouldThrow() {
        assertThrows(IllegalArgumentException.class, () -> {
            ApplianceDialog.createAppliance("", 100, "LG", true, ApplianceType.Television);
        });
    }

    @Test
    public void testCreateWithNullTypeShouldThrow() {
        assertThrows(IllegalArgumentException.class, () -> {
            ApplianceDialog.createAppliance("Пилосос", 500, "Samsung", true, null);
        });
    }

    @Test
    public void testCreateWithNullManufacturerShouldThrow() {
        assertThrows(IllegalArgumentException.class, () -> {
            ApplianceDialog.createAppliance("Телевізор", 150, null, true, ApplianceType.Television);
        });
    }
}
