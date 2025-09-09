package com.example.test;
import com.example.test.MyController;
import Containers.ExtensionCord;
import Containers.Room;
import electricAppliances.*;
import javafx.scene.control.*;
import javafx.scene.paint.Color;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import javafx.scene.layout.AnchorPane;
import java.lang.reflect.Method;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class MyControllerTest {

    private MyController controller;
    private Room room;
    private Kettle kettle;
    private Room parentRoom;
    private Room extensionRoom;

    @BeforeEach
    void setUp() {
        controller = new MyController();
        room = new Room("Кухня", new Appliance[0], new Room[0]);
        kettle = new Kettle("Чайник", 1500, "Philips", true);
        room.addAppliance(kettle);

        // Створюємо головну кімнату та розширення
        parentRoom = new Room("Кімната", new Appliance[0], new Room[0]);
        extensionRoom = new Room("Підкімната", new Appliance[0], new Room[0]);
        parentRoom.addExtension(extensionRoom);
        ArrayList<Room> rooms = new ArrayList<>();
        rooms.add(room);
        controller.setRooms(rooms);
    }

    @Test
    void testToHexString() {
        Color color = Color.rgb(255, 128, 0);
        assertEquals("#FF8000", MyController.toHexString(color));
    }

    @Test
    void testRemoveApplianceRecursive() {
        boolean removed = controller.removeApplianceRecursive(room, kettle);
        assertTrue(removed);
        assertFalse(room.getAppliances().contains(kettle));
    }
    @Test
    void testCheckAndExpandAnchorPaneIncreasesHeight() {
        controller.setAnchorPane(new AnchorPane());
        double initialHeight = controller.getAnchorPane().getPrefHeight();
            controller.checkAndExpandAnchorPane(300);
            assertTrue(controller.getAnchorPane().getPrefHeight() > initialHeight, "PrefHeight має збільшитися після виклику checkAndExpandAnchorPane");
    }
    @Test
    void setChoiceByNameTest(){
        controller.setSearchByName();
        assertEquals(0,controller.getSearchChoice());
    }
    @Test
    void setChoiceByTypeTest(){
        controller.setSearchByType();
        assertEquals(1,controller.getSearchChoice());
    }
    @Test
    void setChoiceByTypeStatus(){
        controller.setSearchByStatus();
        assertEquals(2,controller.getSearchChoice());
    }


    @Test
    void testBuildHomeTreeStructure() {
        TreeItem<Object> root = controller.buildHomeTree(controller.getRooms());
        assertNotNull(root);
        assertEquals("Дім", root.getValue());
        assertEquals(1, root.getChildren().size());
        assertEquals(room, root.getChildren().get(0).getValue());
    }

    @Test
    void testRemoveRoomRecursive() throws Exception{
        // Отримуємо метод за допомогою Reflection
        Method method = MyController.class.getDeclaredMethod("removeRoomRecursive", Room.class, Room.class);
        method.setAccessible(true); // Дозволяємо доступ до private

        // Викликаємо метод через reflection
        boolean result = (boolean) method.invoke(controller, parentRoom, extensionRoom);

        // Перевіряємо, що метод повернув true
        assertTrue(result, "Метод мав повернути true — підкімната знайдена та видалена");

        // Перевіряємо, що підкімната справді видалена з extensions
        assertFalse(parentRoom.getExtensions().contains(extensionRoom), "Підкімната мала бути видалена з extensions");
    }

    @Test
    void testFilterRoomByName() throws Exception {
        // Встановлюємо значення searchChoice = 0 (пошук за назвою)
        var searchChoiceField = MyController.class.getDeclaredField("searchChoice");
        searchChoiceField.setAccessible(true);
        searchChoiceField.setInt(controller, 0);

        // Викликаємо приватний метод filterRoom
        TreeItem<Object> filtered = invokeFilterRoom(room, "Чайник");

        assertNotNull(filtered, "Фільтр мав знайти відповідність");
        assertEquals(1, filtered.getChildren().size(), "Очікувався 1 знайдений прилад");
    }

    // допоміжний метод для виклику приватної логіки через reflection (або перемісти filterRoom у public)
    private TreeItem<Object> invokeFilterRoom(Room room, String criteria) {
        try {
            var method = MyController.class.getDeclaredMethod("filterRoom", Room.class, String.class);
            method.setAccessible(true);
            return (TreeItem<Object>) method.invoke(controller, room, criteria);
        } catch (Exception e) {
            fail("Reflection failed: " + e.getMessage());
            return null;
        }
    }
}