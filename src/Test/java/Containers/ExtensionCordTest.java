package Containers;

import electricAppliances.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ExtensionCordTest {

    private ExtensionCord extensionCord;
    private Appliance kettle;
    private Appliance lamp;

    @BeforeEach
    public void setUp() {
        kettle = new Kettle("Чайник", 1.5, "Bosch", 1.7, true);
        lamp = new Lamp("Лампа", 0.5, "Philips", true, "жовтий", 60);

        extensionCord = new ExtensionCord("Подовжувач", new Appliance[]{kettle, lamp}, new Room[]{}, true);
    }

    @Test
    public void testCalculateConsumptionWhenOn() {
        float expected = (float)(kettle.calculateConsumption() + lamp.calculateConsumption());
        assertEquals(expected, extensionCord.calculateConsumption(), 0.001);
    }

    @Test
    public void testCalculateConsumptionWhenOff() {
        extensionCord.turnOff();
        assertEquals(0.0f, extensionCord.calculateConsumption(), 0.001);
    }

    @Test
    public void testTurnOffAllAppliances() {
        extensionCord.turnOffAllAppliances();
        assertFalse(kettle.check_is_on());
        assertFalse(lamp.check_is_on());
    }

    @Test
    public void testTurnOnAllAppliances() {
        kettle.turnOff();
        lamp.turnOff();
        extensionCord.turnOnAllAppliances();
        assertTrue(kettle.check_is_on());
        assertTrue(lamp.check_is_on());
    }

    @Test
    public void testTurnOffAndOnCord() {
        extensionCord.turnOff();
        assertFalse(extensionCord.checkIsOn());

        extensionCord.turnOn();
        assertTrue(extensionCord.checkIsOn());
    }
}
