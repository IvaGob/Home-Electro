package Database;
import Containers.ExtensionCord;
import Containers.Room;
import Database.DataBase;
import electricAppliances.*;
import org.bson.Document;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Method;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;


public class DataBaseTest {

    @Test
    public void testGetApplianceFromDocument_Kettle() {
        Document doc = new Document("name", "TestKettle")
                .append("electricity_consumption", 2000.0)
                .append("manufacturer", "Philips")
                .append("is_on", true)
                .append("type", "чайник")
                .append("capacity", 1.7);

        DataBase db = new DataBase("mongodb://localhost:27017"); // Підключення не використовується
        Appliance appliance = db.getApplianceFromDocument(doc);

        assertTrue(appliance instanceof Kettle);
        Kettle kettle = (Kettle) appliance;
        assertEquals("TestKettle", kettle.getName());
        assertEquals(1.7, kettle.getCapacity());
        assertTrue(kettle.check_is_on());
    }

    @Test
    public void testGetApplianceFromDocument_RobotVacuum() {
        Document doc = new Document("name", "RoboVac")
                .append("electricity_consumption", 150.0)
                .append("manufacturer", "Xiaomi")
                .append("is_on", true)
                .append("type", "робот пилосмок")
                .append("startTime", "10:30")
                .append("endTime", "12:45");

        DataBase db = new DataBase("mongodb://localhost:27017");
        Appliance appliance = db.getApplianceFromDocument(doc);

        assertTrue(appliance instanceof RobotVacuum);
        RobotVacuum rv = (RobotVacuum) appliance;
        assertArrayEquals(new int[]{10, 30}, rv.getStartTime());
        assertArrayEquals(new int[]{12, 45}, rv.getEndTime());
    }
    @Test
    public void testGetApplianceFromDocument_Lamp() {
        Document doc = new Document("name", "TestLamp")
                .append("electricity_consumption", 60.0)
                .append("manufacturer", "Osram")
                .append("is_on", false)
                .append("type", "лампа")
                .append("brightness", 800.0)
                .append("color", "warm white");

        DataBase db = new DataBase("mongodb://localhost:27017");
        Appliance appliance = db.getApplianceFromDocument(doc);

        assertTrue(appliance instanceof Lamp);
        Lamp lamp = (Lamp) appliance;
        assertEquals("TestLamp", lamp.getName());
        assertEquals(800.0, lamp.getBrightness());
        assertEquals("warm white", lamp.getColor());
        assertFalse(lamp.check_is_on());
    }

    @Test
    public void testGetApplianceFromDocument_WashingMachine() {
        Document doc = new Document("name", "WashMaster")
                .append("electricity_consumption", 500.0)
                .append("manufacturer", "Samsung")
                .append("is_on", true)
                .append("type", "пральна машина")
                .append("capacity", 7.0)
                .append("mode", "вовна");

        DataBase db = new DataBase("mongodb://localhost:27017");
        Appliance appliance = db.getApplianceFromDocument(doc);

        assertTrue(appliance instanceof WashingMachine);
        WashingMachine wm = (WashingMachine) appliance;
        assertEquals("WashMaster", wm.getName());
        assertEquals(7.0, wm.getCapacity());
        assertEquals(WashingModes.wool, wm.getMode());
        assertTrue(wm.check_is_on());
    }

    @Test
    public void testGetApplianceFromDocument_Television() {
        Document doc = new Document("name", "SmartTV")
                .append("electricity_consumption", 120.0)
                .append("manufacturer", "LG")
                .append("is_on", false)
                .append("type", "телевізор")
                .append("volume", 50.0)
                .append("currChannel", 5);

        DataBase db = new DataBase("mongodb://localhost:27017");
        Appliance appliance = db.getApplianceFromDocument(doc);

        assertTrue(appliance instanceof Television);
        Television tv = (Television) appliance;
        assertEquals("SmartTV", tv.getName());
        assertEquals(50.0, tv.getVolume());
        assertEquals(5, tv.getCurrChannel());
        assertFalse(tv.check_is_on());
    }

    @Test
    public void testConvertRoomToDocumentAndBack() {
        DataBase db = new DataBase("mongodb://localhost:27017");

        Room room = new Room("TestRoom", new Appliance[0], new ExtensionCord[0]);
        Lamp lamp = new Lamp("TestLamp", 60.0, "Osram", true, "warm white", 800);
        room.addAppliance(lamp);

        ExtensionCord extension = new ExtensionCord("ExtCord1", new Appliance[0], new ExtensionCord[0], true);
        room.addExtension(extension);

        Document doc = db.convertRoomToDocument(room);
        Room restoredRoom = db.getRoomFromDocument(doc, false);

        assertEquals(room.getName(), restoredRoom.getName());
        assertEquals(room.getAppliances().size(), restoredRoom.getAppliances().size());
        assertEquals(room.getExtensions().size(), restoredRoom.getExtensions().size());

        assertEquals(room.getAppliances().get(0).getName(), restoredRoom.getAppliances().get(0).getName());
        assertTrue(restoredRoom.getExtensions().get(0) instanceof ExtensionCord);
        assertEquals(room.getExtensions().get(0).getName(), restoredRoom.getExtensions().get(0).getName());
    }
    @Test
    public void testConvertApplianceToDocument_Kettle() throws Exception {
        Kettle kettle = new Kettle("MyKettle", 2200, "Bosch", 1.5, true);
        DataBase db = new DataBase("mongodb://localhost:27017");

        Method method = DataBase.class.getDeclaredMethod("convertApplianceToDocument", Appliance.class);
        method.setAccessible(true);
        Document doc = (Document) method.invoke(db, kettle);

        assertEquals("MyKettle", doc.getString("name"));
        assertEquals(2200.0, doc.getDouble("electricity_consumption"));
        assertEquals("Bosch", doc.getString("manufacturer"));
        assertTrue(doc.getBoolean("is_on"));
        assertEquals("чайник", doc.getString("type"));
        assertEquals(1.5, doc.getDouble("capacity"));
    }
    @Test
    void loadAllRoomsTest(){
        DataBase db = new DataBase("mongodb://localhost:27017");
        ArrayList<Room> loadedRooms = db.loadAllRoomsFromDB();
        assertEquals(0,loadedRooms.size());
    }
    @Test
    public void testConvertApplianceToDocument_RobotVacuum() throws Exception {
        int[] start = {8, 15};
        int[] end = {10, 45};
        RobotVacuum rv = new RobotVacuum("Roomba", 100, "iRobot", false, start, end);
        DataBase db = new DataBase("mongodb://localhost:27017");

        Method method = DataBase.class.getDeclaredMethod("convertApplianceToDocument", Appliance.class);
        method.setAccessible(true);
        Document doc = (Document) method.invoke(db, rv);

        assertEquals("Roomba", doc.getString("name"));
        assertEquals(100.0, doc.getDouble("electricity_consumption"));
        assertEquals("iRobot", doc.getString("manufacturer"));
        assertFalse(doc.getBoolean("is_on"));
        assertEquals("робот пилосмок", doc.getString("type"));
        assertEquals("08:15", doc.getString("startTime"));
        assertEquals("10:45", doc.getString("endTime"));
    }
}
