package UI;

import Containers.Room;
import electricAppliances.*;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.*;

public class ApplianceDialog {
    public static Appliance show(Room selectedRoom,ApplianceType type) {
        if (selectedRoom == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING, "Будь ласка, оберіть кімнату.");
            alert.show();
            return null;
        }

        final Appliance[] resultAppliance = new Appliance[1]; // контейнер для результату

        Stage dialogStage = new Stage();
        dialogStage.setTitle("Додати новий пристрій");
        dialogStage.initModality(Modality.APPLICATION_MODAL);

        // Вводи
        TextField nameField = new TextField();
        ComboBox<ApplianceType> typeComboBox = new ComboBox<>();
        typeComboBox.getItems().addAll(ApplianceType.values());
        TextField consumptionField = new TextField();
        TextField manufacturerField = new TextField();
        CheckBox stateCheckbox = new CheckBox("Увімкнено");

        Button addButton = new Button("Додати");

        GridPane grid = new GridPane();
        grid.setPadding(new Insets(10));
        grid.setVgap(8);
        grid.setHgap(10);

        grid.add(new Label("Назва пристрою:"), 0, 0);
        grid.add(nameField, 1, 0);
        grid.add(new Label("Споживання (Вт):"), 0, 2);
        grid.add(consumptionField, 1, 2);
        grid.add(new Label("Виробник:"), 0, 3);
        grid.add(manufacturerField, 1, 3);
        grid.add(stateCheckbox, 1, 4);
        grid.add(addButton, 1, 5);

        addButton.setOnAction(e -> {
            try {
                String name = nameField.getText().trim();
                float consumption = Float.parseFloat(consumptionField.getText().trim());
                String manufacturer = manufacturerField.getText();
                boolean isOn = stateCheckbox.isSelected();

                if (name.isEmpty() || type == null) {
                    throw new IllegalArgumentException("Заповніть всі поля.");
                }
                Appliance newAppliance = createAppliance(name,consumption,manufacturer,isOn,type);
                resultAppliance[0] = newAppliance;
                selectedRoom.addAppliance(resultAppliance[0]);
                dialogStage.close();
            } catch (Exception ex) {
                Alert alert = new Alert(Alert.AlertType.ERROR, "Помилка: " + ex.getMessage());
                alert.show();
            }
        });

        Scene scene = new Scene(grid);
        dialogStage.setScene(scene);
        dialogStage.showAndWait();

        return resultAppliance[0];
    }
    public static Appliance createAppliance(String name, float consumption, String manufacturer, boolean isOn, ApplianceType type) {
        if (name == null || name.trim().isEmpty() || manufacturer == null || type == null) {
            throw new IllegalArgumentException("Недійсні вхідні дані");
        }
        return switch (type) {
            case Lamp -> new Lamp(name, consumption, manufacturer, isOn);
            case Kettle -> new Kettle(name, consumption, manufacturer, isOn);
            case Television -> new Television(name, consumption, manufacturer, isOn);
            case WashingMachine -> new WashingMachine(name, consumption, manufacturer, isOn);
            case RobotVacuum -> new RobotVacuum(name, consumption, manufacturer, isOn);
            default -> throw new IllegalArgumentException("Невідомий тип");
        };
    }

}
