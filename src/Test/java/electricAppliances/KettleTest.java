package electricAppliances;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class KettleTest {

    @Test
    public void testConstructorWithCapacity() {
        Kettle kettle = new Kettle("Test Kettle", 1500.0, "Philips", 1.7, true);
        assertEquals("Test Kettle", kettle.getName());
        assertEquals(1500.0, kettle.calculateConsumption());
        assertEquals("Philips", kettle.getManufacturer());
        assertTrue(kettle.check_is_on());
        assertEquals(1.7, kettle.getCapacity());
        assertEquals(ApplianceType.Kettle, kettle.getType());
    }

    @Test
    public void testConstructorDefaultCapacity() {
        Kettle kettle = new Kettle("Default Kettle", 2000.0, "Bosch", false);
        assertEquals(2.0, kettle.getCapacity());
    }

    @Test
    public void testSetCapacity() {
        Kettle kettle = new Kettle("Test Kettle", 1200.0, "Tefal", 1.5, true);
        kettle.setCapacity(2.2);
        assertEquals(2.2, kettle.getCapacity());
    }
    @Test
    void testSetName(){
        Kettle kettle = new Kettle("Test Kettle", 1200.0, "Tefal", 1.5, true);
        kettle.setName("a");
        assertNotEquals("Test Kettle",kettle.getName());
    }
    @Test
    void testSetManufacturer(){
        Kettle kettle = new Kettle("Test Kettle", 1200.0, "Tefal", 1.5, true);
        kettle.setManufacturer("a");
        assertNotEquals("Tefal",kettle.getManufacturer());
    }
    @Test
    void testSetConsumptionWhenOn(){
        Kettle kettle = new Kettle("Test Kettle", 1200.0, "Tefal", 1.5, true);
        kettle.setElectricity_consumption(1);
        assertNotEquals(1200,kettle.getElectricity_consumption());
    }
    @Test
    void testSetConsumptionWhenOff(){
        Kettle kettle = new Kettle("Test Kettle", 1200.0, "Tefal", 1.5, false);
        kettle.setElectricity_consumption(1);
        assertNotEquals(0,kettle.getElectricity_consumption());
    }
    @Test
    void testToString(){
        Kettle kettle = new Kettle("Test Kettle", 1200.0, "Tefal", 1.5, true);
        assertEquals(kettle.getName(),kettle.toString());
    }
    @Test
    public void testGetType() {
        Kettle kettle = new Kettle("Test Kettle", 1200.0, "Tefal", 1.5, true);
        assertEquals(ApplianceType.Kettle, kettle.getType());
    }
}
