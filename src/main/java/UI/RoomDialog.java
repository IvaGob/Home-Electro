package UI;

import Containers.ExtensionCord;
import Containers.Room;
import electricAppliances.*;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class RoomDialog {
    public static Room showRoomDialog(Room selectedRoom) {
        final Room[] createdRoom = new Room[1];

        Stage dialogStage = new Stage();
        dialogStage.setTitle(selectedRoom == null ? "Створити нову кімнату" : "Створити нове розширення");
        dialogStage.initModality(Modality.APPLICATION_MODAL);

        // Поле для імені кімнати
        TextField nameField = new TextField();
        CheckBox isOnCheckbox = new CheckBox("Увімкнено (лише для розширення)");

        Button createButton = new Button("Створити");

        GridPane grid = new GridPane();
        grid.setPadding(new Insets(10));
        grid.setVgap(8);
        grid.setHgap(10);

        grid.add(new Label("Назва кімнати:"), 0, 0);
        grid.add(nameField, 1, 0);

        // Якщо це розширення, показати CheckBox для стану
        if (selectedRoom != null) {
            grid.add(isOnCheckbox, 1, 1);
        }

        grid.add(createButton, 1, 2);

        createButton.setOnAction(e -> {
            try {
                String roomName = nameField.getText().trim();

                if (selectedRoom == null) {
                    // Звичайна кімната
                    createdRoom[0] = createRoom(roomName);
                } else {
                    // Розширення (ExtensionCord)
                    createdRoom[0] = createExtension(roomName,isOnCheckbox.isSelected(),selectedRoom);
                }
                dialogStage.close();
            } catch (Exception ex) {
                Alert alert = new Alert(Alert.AlertType.ERROR, "Помилка: " + ex.getMessage());
                alert.show();
            }
        });

        Scene scene = new Scene(grid);
        dialogStage.setScene(scene);
        dialogStage.showAndWait();

        return createdRoom[0];
    }
    public static Room createRoom(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Назва кімнати не може бути порожньою.");
        }
        return new Room(name.trim(), new Appliance[0], new Room[0]);
    }

    public static ExtensionCord createExtension(String name, boolean isOn, Room parent) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Назва розширення не може бути порожньою.");
        }
        if (parent == null) {
            throw new IllegalArgumentException("Батьківська кімната не вказана.");
        }

        ExtensionCord extension = new ExtensionCord(name.trim(), new Appliance[0], new Room[0], isOn);
        parent.addExtension(extension);
        return extension;
    }
}
