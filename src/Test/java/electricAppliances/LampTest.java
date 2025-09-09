package electricAppliances;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LampTest {

    @Test
    public void testConstructorWithAllParameters() {
        Lamp lamp = new Lamp("Desk Lamp", 60.0, "Philips", true, "#ff0000", 0.75);

        assertEquals("Desk Lamp", lamp.getName());
        assertEquals(60.0, lamp.getElectricity_consumption());
        assertEquals("Philips", lamp.getManufacturer());
        assertTrue(lamp.check_is_on());
        assertEquals("#ff0000", lamp.getColor());
        assertEquals(0.75, lamp.getBrightness());
    }

    @Test
    public void testConstructorWithDefaults() {
        Lamp lamp = new Lamp("Bedside Lamp", 40.0, "LG", false);

        assertEquals("#ffffff", lamp.getColor());
        assertEquals(1.0, lamp.getBrightness());
        assertFalse(lamp.check_is_on());
    }

    @Test
    public void testSetAndGetColor() {
        Lamp lamp = new Lamp("Test Lamp", 50.0, "Test", true);
        lamp.setColor("#00ff00");
        assertEquals("#00ff00", lamp.getColor());
    }

    @Test
    public void testSetBrightnessWithinRange() {
        Lamp lamp = new Lamp("Test Lamp", 50.0, "Test", true);
        lamp.setBrightness(0.5);
        assertEquals(0.5, lamp.getBrightness());
    }

    @Test
    public void testSetBrightnessTooHigh() {
        Lamp lamp = new Lamp("Test Lamp", 50.0, "Test", true);
        lamp.setBrightness(2.0);
        assertEquals(1.0, lamp.getBrightness());
    }

    @Test
    public void testSetBrightnessTooLow() {
        Lamp lamp = new Lamp("Test Lamp", 50.0, "Test", true);
        lamp.setBrightness(-0.3);
        assertEquals(0.0, lamp.getBrightness());
    }

    @Test
    public void testCalculateConsumptionWhenOn() {
        Lamp lamp = new Lamp("Test Lamp", 100.0, "Test", true);
        lamp.setBrightness(0.5);
        assertEquals(50.0, lamp.calculateConsumption());
    }

    @Test
    public void testCalculateConsumptionWhenOff() {
        Lamp lamp = new Lamp("Test Lamp", 100.0, "Test", false);
        lamp.setBrightness(0.8);
        assertEquals(0.0, lamp.calculateConsumption());
    }

    @Test
    public void testGetType() {
        Lamp lamp = new Lamp("Test Lamp", 30.0, "Test", true);
        assertEquals(ApplianceType.Lamp, lamp.getType());
    }
}

