package electricAppliances;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class WashingMachineTest {

    @Test
    public void testConstructorWithAllParams() {
        WashingMachine wm = new WashingMachine("Bosch", 200.0, "Bosch", 7.5, true, WashingModes.wool);
        assertEquals("Bosch", wm.getName());
        assertEquals(200.0, wm.getElectricity_consumption());
        assertEquals("Bosch", wm.getManufacturer());
        assertTrue(wm.check_is_on());
        assertEquals(7.5, wm.getCapacity());
        assertEquals(WashingModes.wool, wm.getMode());
    }

    @Test
    public void testConstructorWithDefaults() {
        WashingMachine wm = new WashingMachine("LG", 180.0, "LG", false);
        assertEquals(5.0, wm.getCapacity());
        assertEquals(WashingModes.fastClean, wm.getMode());
    }

    @Test
    public void testSetAndGetCapacity() {
        WashingMachine wm = new WashingMachine("Samsung", 150.0, "Samsung", false);
        wm.setCapacity(10.0);
        assertEquals(10.0, wm.getCapacity());
    }

    @Test
    public void testSetAndGetModeEnum() {
        WashingMachine wm = new WashingMachine("Whirlpool", 170.0, "Whirlpool", false);
        wm.setMode(WashingModes.superEcoWash);
        assertEquals(WashingModes.superEcoWash, wm.getMode());
    }

    @Test
    public void testSetModeByStringValidCases() {
        WashingMachine wm = new WashingMachine("Indesit", 160.0, "Indesit", false);

        wm.setMode("швидке прання");
        assertEquals(WashingModes.fastClean, wm.getMode());

        wm.setMode("супер швидке прання");
        assertEquals(WashingModes.superFastClean, wm.getMode());

        wm.setMode("вовна");
        assertEquals(WashingModes.wool, wm.getMode());

        wm.setMode("super eco wash");
        assertEquals(WashingModes.superEcoWash, wm.getMode());

        wm.setMode("bubble soak");
        assertEquals(WashingModes.bubbleSoak, wm.getMode());

        wm.setMode("eco drum clean");
        assertEquals(WashingModes.ecoDrumClean, wm.getMode());
    }

    @Test
    public void testGetModeString() {
        WashingMachine wm = new WashingMachine("BrandX", 155.0, "BrandX", false);
        wm.setMode(WashingModes.bubbleSoak);
        assertEquals("bubble soak", wm.getModeString());
    }
    @Test
    public void testModeToString() {
        assertEquals("bubble soak", WashingModes.bubbleSoak.toString());
    }
    @Test
    public void testGetType() {
        WashingMachine wm = new WashingMachine("BrandY", 190.0, "BrandY", false);
        assertEquals(ApplianceType.WashingMachine, wm.getType());
    }
}
