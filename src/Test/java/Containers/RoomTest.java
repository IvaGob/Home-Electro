package Containers;

import electricAppliances.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class RoomTest {
    private Room room;
    private Appliance kettle;
    private Appliance lamp;
    private Appliance washingMachine;

    @BeforeEach
    public void setUp() {
        kettle = new Kettle("Чайник", 1.5, "Bosch", 1.7, true);
        lamp = new Lamp("Лампа", 0.5, "Philips", false, "жовтий", 70);
        washingMachine = new WashingMachine("Пральна", 2.0, "LG", 7, true, WashingModes.superFastClean);

        room = new Room("Кухня", new Appliance[]{kettle, lamp}, new Room[]{});
    }
    @Test
    void setNameTest(){
        String name = room.getName();
        room.setName("Test");
        assertNotEquals(name,room.getName());
    }
    @Test
    void testRoom(){
        // Arrange
        String expectedName = "Кухня";
        // Act
        Room room = new Room(expectedName);
        // Assert
        assertEquals(expectedName, room.getName(), "Name should be set correctly");
        assertNotNull(room.getAppliances(), "Appliances list should not be null");
        assertTrue(room.getAppliances().isEmpty(), "Appliances list should be empty");
        assertNotNull(room.getExtensions(), "Extensions list should not be null");
        assertTrue(room.getExtensions().isEmpty(), "Extensions list should be empty");
    }
    @Test
    public void testAddAppliance() {
        int initialCount = room.countAppliances();
        room.addAppliance(washingMachine);
        assertEquals(initialCount + 1, room.countAppliances());
    }

    @Test
    public void testRemoveAppliance() {
        room.removeAppliance(kettle);
        assertEquals(1, room.countAppliances());
        assertFalse(room.getAppliances().contains(kettle));
    }

    @Test
    public void testAddExtension() {
        Room extension = new Room("Подовжувач", new Appliance[]{}, new Room[]{});
        room.addExtension(extension);
        assertTrue(room.getExtensions().contains(extension));
    }
    @Test
    public void testRemoveExtension() {
        Room extension = new Room("Подовжувач", new Appliance[]{}, new Room[]{});
        room.removeExtension(extension);
        assertFalse(room.getExtensions().contains(extension));
    }

    @Test
    public void testCalculateConsumption() {
        Room extension1 = new Room("1");
        extension1.addAppliance(new Kettle("test",1,"testM",true));
        room.addExtension(extension1);
        Room extension2 = new Room("2");
        extension2.addAppliance(new Kettle("test",2,"testM",true));
        room.addExtension(extension2);
        //
        assertEquals(4.5, room.calculateConsumption(), 0.001);
    }

    @Test
    public void testSortByNameAscending() {
        room.sortByName(true);
        assertEquals("Лампа", room.getAppliances().get(0).getName());
    }
    @Test
    public void testSortByConsumptionAscending() {
        room.sortByConsumption(false);
        assertEquals("Чайник", room.getAppliances().get(0).getName());
    }
    @Test
    public void testSortByConsumptionDescending() {
        room.sortByConsumption(true);
        assertEquals("Лампа", room.getAppliances().get(0).getName());
    }

    @Test
    public void testSortExtensionsByConsumptionAscending() {
        Room extension1 = new Room("1");
        extension1.addAppliance(new Kettle("test",1,"testM",true));
        room.addExtension(extension1);
        Room extension2 = new Room("1");
        extension2.addAppliance(new Kettle("test",2,"testM",true));
        room.addExtension(extension2);
        room.sortExtensionsByConsumption(false);
        assertEquals("1", room.getExtensions().get(0).getName());
    }
    @Test
    public void testSortExtensionsByConsumptionDescending() {
        Room extension1 = new Room("1");
        extension1.addAppliance(new Kettle("test",1,"testM",true));
        room.addExtension(extension1);
        Room extension2 = new Room("2");
        extension2.addAppliance(new Kettle("test",2,"testM",true));
        room.addExtension(extension2);
        room.sortExtensionsByConsumption(true);
        assertEquals("2", room.getExtensions().get(0).getName());
    }
    @Test
    void countAppliancesTest(){
        Room extension1 = new Room("1");
        extension1.addAppliance(new Kettle("test",1,"testM",true));
        room.addExtension(extension1);
        Room extension2 = new Room("2");
        extension2.addAppliance(new Kettle("test",2,"testM",true));
        room.addExtension(extension2);
        assertEquals(4,room.countAppliances());
    }

    @Test
    public void testSortByNameDescending() {
        room.sortByName(false);
        assertEquals("Чайник", room.getAppliances().get(0).getName());
    }

    @Test
    public void testFindByName() {
        ArrayList<Appliance> found = room.find("Чайник");
        assertEquals(1, found.size());
        assertEquals("Чайник", found.get(0).getName());
    }

    @Test
    public void testFindByType() {
        ArrayList<Appliance> found = room.find(ApplianceType.Kettle);
        assertEquals(1, found.size());
        assertEquals("Чайник", found.get(0).getName());
    }

    @Test
    public void testFindByStatus() {
        ArrayList<Appliance> onAppliances = room.find(true);
        assertEquals(1, onAppliances.size());
        assertEquals("Чайник", onAppliances.get(0).getName());

        ArrayList<Appliance> offAppliances = room.find(false);
        assertEquals(1, offAppliances.size());
        assertEquals("Лампа", offAppliances.get(0).getName());
    }

    @Test
    public void testToStringReturnsName() {
        assertEquals("Кухня", room.toString());
    }
}
