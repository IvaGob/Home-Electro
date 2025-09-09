package com.example.test;

import Containers.ExtensionCord;
import Containers.Room;
import Database.DataBase;
import ExceptionHandler.GlobalExceptionHandler;
import Log.AppLogger;
import UI.ApplianceDialog;
import UI.RoomDialog;
import electricAppliances.Appliance;
import electricAppliances.*;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Orientation;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import java.util.logging.Logger;
import java.util.logging.Level;


public class MyController implements Initializable {
    @FXML
    private TreeView treeView;
    @FXML
    private AnchorPane anchorPane;
    @FXML
    private TextField searchField;


    //Змінні
    private double nextLabelY = 10; // координата Y для розміщення наступного label
    private ArrayList<Room> rooms;
    private DataBase dataBase = new DataBase("mongodb+srv://dacko7462:Sn3lbdNgahhLif4S@homeelectronics.rthkezv.mongodb.net/?retryWrites=true&w=majority&appName=HomeElectronics");
    private Appliance currAppliance;
    private int searchChoice = 0;
    private Room selectedRoom;
    private static final Logger logger = AppLogger.getLogger();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        logger.info("Ініціалізація контролера.");
        try{
            rooms = dataBase.loadAllRoomsFromDB();
            TreeItem<Object> root = buildHomeTree(rooms);

            treeView.setRoot(root);
            treeView.setShowRoot(false);
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Критична помилка під час ініціалізації контролера", e);
        }

    }
    public void setDataBase(DataBase iDataBase){
        dataBase = iDataBase;
    }
    public ArrayList<Room> getRooms(){
        return rooms;
    }
    public void setRooms(ArrayList<Room> irooms){
        rooms = irooms;
    }
    public void setSearchChoice(int choice){
        searchChoice = choice;
    }
    public int getSearchChoice(){
        return searchChoice;
    }
    public AnchorPane getAnchorPane(){
        return  anchorPane;
    }
    public void setAnchorPane(AnchorPane anchPane){
        anchorPane = anchPane;
    }

    public void selectItem() {
        logger.info("Вибір елементу з TreeView");
        try{
            TreeItem<Object> item = (TreeItem<Object>) treeView.getSelectionModel().getSelectedItem();
            if (item == null) return;

            Object value = item.getValue();
            if(value instanceof Room) selectedRoom = (Room)value;
            anchorPane.getChildren().clear();
            nextLabelY = 10; // скинути вертикальну позицію
            generateUIElements(value);
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Критична помилка під час вибору елементу TreeView", e);
        }
    }
    //Метод для відображення елементів для різних класів
    public void generateUIElements(Object value){
        if (value instanceof Room) {
            generateElementsForRoom(value);
        } else if (value instanceof Appliance) {
            Appliance appliance = (Appliance) value;
            generateBseElementsForAppliance(appliance);
            List<Node> dynamicFields = new ArrayList<>();

            if (appliance instanceof Lamp lamp) {
                generateElementsForLamp(lamp,dynamicFields);
            } else if (appliance instanceof Kettle kettle) {
                generateElementsForKettle(kettle,dynamicFields);
            } else if (appliance instanceof Television tv) {
                generateElementsForTelevision(tv,dynamicFields);
            } else if (appliance instanceof RobotVacuum robotVacuum){
                generateElementsForRobotVacuum(robotVacuum, dynamicFields);
            } else if (appliance instanceof WashingMachine washingMachine){
                generateElementsForWashingMachine(washingMachine,dynamicFields);
            }
            Separator bottomSeparator = new Separator(Orientation.HORIZONTAL);
            bottomSeparator.setLayoutY(nextLabelY);
            checkAndExpandAnchorPane(20);
            bottomSeparator.setLayoutX(10);
            bottomSeparator.setPrefWidth(140);


            // Кнопка "Змінити"
            Button updateButton = new Button("Змінити");
            updateButton.setLayoutX(10);
            updateButton.setLayoutY(nextLabelY);

            updateButton.setOnAction(e -> {
                try {
                    if (currAppliance instanceof Lamp lamp) {
                        double brightness = ((Slider)dynamicFields.get(1)).getValue();
                        String color = toHexString(((ColorPicker) dynamicFields.get(3)).getValue());
                        lamp.setBrightness(brightness);
                        lamp.setColor(color);
                    } else if (currAppliance instanceof Kettle kettle) {
                        double cap = Double.parseDouble(((TextField) dynamicFields.get(1)).getText());
                        kettle.setCapacity(cap);
                    } else if (currAppliance instanceof Television tv) {
                        double vol = Double.parseDouble(((TextField) dynamicFields.get(1)).getText());
                        int ch = Integer.parseInt(((TextField) dynamicFields.get(3)).getText());
                        tv.setVolume(vol);
                        tv.setCurrChannel(ch);
                    } else if(currAppliance instanceof WashingMachine washingMachine){
                        double cap = Double.parseDouble(((TextField) dynamicFields.get(1)).getText());
                        washingMachine.setCapacity(cap);
                        washingMachine.setMode(((ChoiceBox<WashingModes>) dynamicFields.get(3)).getValue());
                    } else if(currAppliance instanceof RobotVacuum robotVacuum){
                        int[] startTime = new int[2];
                        startTime[0] = (int)((Spinner)dynamicFields.get(1)).getValue();
                        startTime[1] = (int)((Spinner)dynamicFields.get(3)).getValue();
                        robotVacuum.setStartTime(startTime);
                        int[] endTime = new int[2];
                        endTime[0] = (int)((Spinner)dynamicFields.get(5)).getValue();
                        endTime[1] = (int)((Spinner)dynamicFields.get(7)).getValue();
                        robotVacuum.setEndTime(endTime);
                    }

                    // Оновити TreeView, якщо потрібно
                    selectItem();
                } catch (Exception ex) {
                    System.err.println("Помилка при оновленні: " + ex.getMessage());
                }
            });

            // Кнопка "Видалити"
            Button deleteButton = new Button("Видалити");
            deleteButton.setLayoutX(90);
            deleteButton.setLayoutY(nextLabelY);

            deleteButton.setOnAction(e -> {
                deleteAppliance(currAppliance);
                currAppliance = null;
                treeView.setRoot(buildHomeTree(rooms)); // оновити дерево
                anchorPane.getChildren().clear();
            });

            anchorPane.getChildren().addAll(dynamicFields);
            anchorPane.getChildren().add(bottomSeparator);
            anchorPane.getChildren().add(updateButton);
            anchorPane.getChildren().add(deleteButton);
            checkAndExpandAnchorPane(40);
        } else {
            Label label = new Label(value.toString());
            label.setFont(Font.font("System", 20));
            label.setLayoutX(10);
            label.setLayoutY(nextLabelY);
            anchorPane.getChildren().add(label);
        }
    }
    //
    public void checkAndExpandAnchorPane(int value) {
        if (nextLabelY + value > anchorPane.getPrefHeight()) {
            anchorPane.setPrefHeight(nextLabelY + value);
        }
        nextLabelY+=value;
    }
    //
    private void generateElementsForRoom(Object value){
        Room room = (Room) value;
        Label nameLabel;
        if(room instanceof ExtensionCord){
            nameLabel = new Label("Подовжувач: " + room.getName());
        } else{
            nameLabel = new Label("Кімната: " + room.getName());
        }

        //nameLabel.setFont(Font.font("System", 20));
        nameLabel.setLayoutX(10);
        nameLabel.setLayoutY(nextLabelY);
        anchorPane.getChildren().add(nameLabel);
        checkAndExpandAnchorPane(30);

        Label consumptionLabel = new Label("Сумарне споживання: "+((Room)room).calculateConsumption());
        consumptionLabel.setLayoutX(10);
        consumptionLabel.setLayoutY(nextLabelY);
        checkAndExpandAnchorPane(30);
        anchorPane.getChildren().add(consumptionLabel);
        if(room instanceof ExtensionCord){
            Boolean isOn = ((ExtensionCord) room).checkIsOn();
            if(isOn){
                Label statusLabel = new Label("Стан: увімкнуто");
            } else{
                Label statusLabel = new Label("Стан: вимкнуто");
            }
            CheckBox checkOn = new CheckBox("Увімкнути:");
            checkOn.setSelected(((ExtensionCord) room).checkIsOn());
            checkOn.setLayoutX(10);
            checkOn.setLayoutY(nextLabelY);
            // Додаємо слухача до зміни стану CheckBox
            checkOn.selectedProperty().addListener((observable, oldValue, newValue) -> {
                if(newValue){
                    ((ExtensionCord) room).turnOn();
                } else {
                    ((ExtensionCord) room).turnOff();
                }
                selectItem();
            });
            anchorPane.getChildren().add(checkOn);
            checkAndExpandAnchorPane(30);
            // Кнопки Увімкнути все / Вимкнути все
            Button turnOnAllButton = new Button("Увімк. все");
            turnOnAllButton.setLayoutX(10);
            turnOnAllButton.setLayoutY(nextLabelY);
            turnOnAllButton.setOnAction(e -> {
                ((ExtensionCord) room).turnOnAllAppliances();
                selectItem(); // оновити відображення
            });

            Button turnOffAllButton = new Button("Вимк. все");
            turnOffAllButton.setLayoutX(100);
            turnOffAllButton.setLayoutY(nextLabelY);
            turnOffAllButton.setOnAction(e -> {
                ((ExtensionCord) room).turnOffAllAppliances();
                selectItem(); // оновити відображення
            });

            anchorPane.getChildren().addAll(turnOnAllButton, turnOffAllButton);
            nextLabelY += 40;
        }
        // Кнопка "Видалити кімнату"
        Button deleteRoomButton = new Button("Видалити");
        deleteRoomButton.setLayoutX(10);
        deleteRoomButton.setLayoutY(nextLabelY);
        nextLabelY += 40;

        deleteRoomButton.setOnAction(e -> {
            deleteRoom((Room) value);
            selectedRoom = null;
            treeView.setRoot(buildHomeTree(rooms));
            anchorPane.getChildren().clear();
        });

        anchorPane.getChildren().add(deleteRoomButton);

    }
    public void generateBseElementsForAppliance(Appliance appliance){
        currAppliance = appliance;

        Label nameLabel = new Label("Назва: " + appliance.getName());
        nameLabel.setLayoutX(10);
        nameLabel.setLayoutY(nextLabelY);
        anchorPane.getChildren().add(nameLabel);
        nextLabelY += 30;

        Label typeLabel = new Label("Тип: " + appliance.getType());
        typeLabel.setLayoutX(10);
        typeLabel.setLayoutY(nextLabelY);
        anchorPane.getChildren().add(typeLabel);
        nextLabelY += 30;

        Label manufacturerLabel = new Label("Виробник: " + appliance.getManufacturer());
        manufacturerLabel.setLayoutX(10);
        manufacturerLabel.setLayoutY(nextLabelY);
        anchorPane.getChildren().add(manufacturerLabel);
        nextLabelY += 30;

        Label consumptionLabel = new Label("Споживання: " + appliance.calculateConsumption());
        consumptionLabel.setLayoutX(10);
        consumptionLabel.setLayoutY(nextLabelY);
        anchorPane.getChildren().add(consumptionLabel);
        nextLabelY += 30;

        String onString;
        if(appliance.check_is_on()){
            onString = "працює";
        } else {
            onString = "вимкнуто";
        }
        Label isOnLabel = new Label("Стан: " + onString);
        isOnLabel.setLayoutX(10);
        isOnLabel.setLayoutY(nextLabelY);
        anchorPane.getChildren().add(isOnLabel);
        nextLabelY += 30;

        Separator separator = new Separator(Orientation.HORIZONTAL);
        separator.setLayoutY(nextLabelY);
        checkAndExpandAnchorPane(10);
        separator.setLayoutX(10);
        separator.setPrefWidth(140);
        anchorPane.getChildren().add(separator);
        CheckBox checkOn = new CheckBox("Увімкнути:");
        checkOn.setSelected(appliance.check_is_on());
        checkOn.setLayoutX(10);
        checkOn.setLayoutY(nextLabelY);
        // Додаємо слухача до зміни стану CheckBox
        checkOn.selectedProperty().addListener((observable, oldValue, newValue) -> {
            if(newValue){
                appliance.turnOn();
            } else {
                appliance.turnOff();
            }
            selectItem();
        });
        anchorPane.getChildren().add(checkOn);
        checkAndExpandAnchorPane(30);

    }
    public void generateElementsForLamp(Lamp lamp, List<Node> dynamicFields){
        Label brightnessLabel = new Label("Яскравість: " + lamp.getBrightness());
        brightnessLabel.setLayoutX(10);
        brightnessLabel.setLayoutY(nextLabelY);
        checkAndExpandAnchorPane(30);
        dynamicFields.add(brightnessLabel);

        Slider brightnessSlider = new Slider(0,1,lamp.getBrightness());
        brightnessSlider.setLayoutX(10);
        brightnessSlider.setLayoutY(nextLabelY);
        dynamicFields.add(brightnessSlider);
        nextLabelY += 30;

        Label colorLabel = new Label("Колір: ");
        colorLabel.setLayoutX(10);
        colorLabel.setLayoutY(nextLabelY);
        checkAndExpandAnchorPane(30);
        dynamicFields.add(colorLabel);

//                TextField colorField = new TextField(lamp.getColor());
        ColorPicker colorField = new ColorPicker(Color.web(lamp.getColor()));
        colorField.setLayoutX(10);
        colorField.setLayoutY(nextLabelY);
        colorField.setPromptText("Колір");
        dynamicFields.add(colorField);
        nextLabelY += 40;
    }
    public void generateElementsForKettle(Kettle kettle, List<Node> dynamicFields){
        //
        Label capacityLabel = new Label("Об'єм:");
        capacityLabel.setLayoutX(10);
        capacityLabel.setLayoutY(nextLabelY);
        checkAndExpandAnchorPane(30);
        dynamicFields.add(capacityLabel);
        //
        TextField capacityField = new TextField(String.valueOf(kettle.getCapacity()));
        capacityField.setLayoutX(10);
        capacityField.setLayoutY(nextLabelY);
        capacityField.setPromptText("Обʼєм (л)");
        dynamicFields.add(capacityField);
        checkAndExpandAnchorPane(30);
    }
    public void generateElementsForTelevision(Television tv,List<Node> dynamicFields){
        Label volumeLabel = new Label("Гучність: ");
        volumeLabel.setLayoutX(10);
        volumeLabel.setLayoutY(nextLabelY);
        checkAndExpandAnchorPane(30);
        dynamicFields.add(volumeLabel);
        //
        TextField volumeField = new TextField(String.valueOf(tv.getVolume()));
        volumeField.setLayoutX(10);
        volumeField.setLayoutY(nextLabelY);
        volumeField.setPromptText("Гучність");
        dynamicFields.add(volumeField);
        checkAndExpandAnchorPane(30);
        //
        Label currChannelLabel = new Label("Поточний канал: "+tv.getCurrChannelName());
        currChannelLabel.setLayoutX(10);
        currChannelLabel.setLayoutY(nextLabelY);
        checkAndExpandAnchorPane(30);
        dynamicFields.add(currChannelLabel);
        //
        TextField channelField = new TextField(String.valueOf(tv.getCurrChannel()));
        channelField.setLayoutX(10);
        channelField.setLayoutY(nextLabelY);
        channelField.setPromptText("Канал");
        dynamicFields.add(channelField);
        checkAndExpandAnchorPane(30);
    }
    public void generateElementsForRobotVacuum(RobotVacuum robotVacuum, List<Node> dynamicFields){
        Label startLabel = new Label("Start Time:");
        startLabel.setLayoutY(nextLabelY);
        startLabel.setLayoutX(10);
        checkAndExpandAnchorPane(30);
        dynamicFields.add(startLabel);
        //
        Spinner<Integer> startHourSpinner = new Spinner<>();
        startHourSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 23, robotVacuum.getStartTime()[0]));
        startHourSpinner.setLayoutX(10);
        startHourSpinner.setLayoutY(nextLabelY);
        startHourSpinner.setPrefWidth(60);
        dynamicFields.add(startHourSpinner);
        //
        Label separateLabelStart = new Label(":");
        separateLabelStart.setLayoutX(80);
        separateLabelStart.setLayoutY(nextLabelY);
        dynamicFields.add(separateLabelStart);
        //
        Spinner<Integer> startMinuteSpinner = new Spinner<>();
        startMinuteSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 59, robotVacuum.getStartTime()[1]));
        startMinuteSpinner.setLayoutY(nextLabelY);
        startMinuteSpinner.setLayoutX(90);
        startMinuteSpinner.setPrefWidth(60);
        dynamicFields.add(startMinuteSpinner);
        checkAndExpandAnchorPane(30);
        // === End Time ===
        Label endLabel = new Label("End Time:");
        endLabel.setLayoutY(nextLabelY);
        endLabel.setLayoutX(10);
        dynamicFields.add(endLabel);
        checkAndExpandAnchorPane(30);
        //
        Spinner<Integer> endHourSpinner = new Spinner<>();
        endHourSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 23, robotVacuum.getEndTime()[0]));
        endHourSpinner.setLayoutY(nextLabelY);
        endHourSpinner.setPrefWidth(60);
        endHourSpinner.setLayoutX(10);
        dynamicFields.add(endHourSpinner);
        //
        Label separateLabelEnd = new Label(":");
        separateLabelEnd.setLayoutX(80);
        separateLabelEnd.setLayoutY(nextLabelY);
        dynamicFields.add(separateLabelEnd);
        //
        Spinner<Integer> endMinuteSpinner = new Spinner<>();
        endMinuteSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 59, robotVacuum.getEndTime()[1]));
        endMinuteSpinner.setPrefWidth(60);
        endMinuteSpinner.setLayoutY(nextLabelY);
        endMinuteSpinner.setLayoutX(90);
        dynamicFields.add(endMinuteSpinner);
        checkAndExpandAnchorPane(30);
    }
    public void generateElementsForWashingMachine(WashingMachine washingMachine, List<Node> dynamicFields) {
        // Label для об'єму
        Label capacityLabel = new Label("Об'єм: ");
        capacityLabel.setLayoutX(10);
        capacityLabel.setLayoutY(nextLabelY);
        dynamicFields.add(capacityLabel);
        checkAndExpandAnchorPane(30);
        //
        TextField capacityField = new TextField(String.valueOf(washingMachine.getCapacity()));
        capacityField.setLayoutX(10);
        capacityField.setLayoutY(nextLabelY);
        capacityField.setPromptText("Обʼєм (л)");
        dynamicFields.add(capacityField);
        checkAndExpandAnchorPane(30);
        // Label для режиму
        Label modeLabel = new Label("Режим:");
        modeLabel.setLayoutX(10);
        modeLabel.setLayoutY(nextLabelY);
        dynamicFields.add(modeLabel);
        checkAndExpandAnchorPane(30);

        // ChoiceBox для вибору режиму
        ChoiceBox<WashingModes> modeChoiceBox = new ChoiceBox<>();
        modeChoiceBox.getItems().addAll(WashingModes.values());
        modeChoiceBox.setValue(washingMachine.getMode()); // встановити поточний режим
        modeChoiceBox.setLayoutX(10);
        modeChoiceBox.setLayoutY(nextLabelY);
        checkAndExpandAnchorPane(30);
        dynamicFields.add(modeChoiceBox);
    }

    private void deleteAppliance(Appliance appliance) {
        logger.info("Видалення пристрою{"+appliance.getName()+"}.");

        try {
            for (Room room : rooms) {
                if (removeApplianceRecursive(room, appliance)) break;
            }
        } catch (Exception e) {
            logger.log(Level.SEVERE,"Критична помилка при видаленні пристрою{"+appliance.getName()+"}.");
        }
    }

    public boolean removeApplianceRecursive(Room room, Appliance appliance) {
        if (room.getAppliances().contains(appliance)) {
            room.removeAppliance(appliance);
            return true;
        }
        for (Room ext : room.getExtensions()) {
            if (removeApplianceRecursive(ext, appliance)) return true;
        }
        return false;
    }

    public TreeItem<Object> buildHomeTree(ArrayList<Room> rooms) {
        TreeItem<Object> root = new TreeItem<>("Дім");

        for (Room room : rooms) {
            root.getChildren().add(buildRoomTree(room));
        }

        return root;
    }
    public TreeItem<Object> buildRoomTree(Room room) {
        TreeItem<Object> roomNode = new TreeItem<>(room);

        // Прилади як листя
        for (Appliance appliance : room.getAppliances()) {
            roomNode.getChildren().add(new TreeItem<>(appliance));
        }

        // Рекурсія для extensions
        for (Room extension : room.getExtensions()) {
            roomNode.getChildren().add(buildRoomTree(extension));
        }

        return roomNode;
    }
    public void saveToDatabase(){
        dataBase.saveRooms(rooms);
    }


    public static String toHexString(Color color) {
        return String.format("#%02X%02X%02X",
                (int)(color.getRed() * 255),
                (int)(color.getGreen() * 255),
                (int)(color.getBlue() * 255));
    }
    //Методи для сортування дерева
    private void sortAllRooms(java.util.function.Consumer<Room> sorter) {
        for (Room room : rooms) {
            applySortingRecursively(room, sorter);
        }
        treeView.setRoot(buildHomeTree(rooms));
    }
    private void applySortingRecursively(Room room, java.util.function.Consumer<Room> sorter) {
        sorter.accept(room); // сортування приладів і extensions у поточній кімнаті
        for (Room ext : room.getExtensions()) {
            applySortingRecursively(ext, sorter); // рекурсивно по підкімнатах
        }
    }
    @FXML
    private void sortByNameAscending() {
        sortAllRooms((room) -> room.sortByName(false));
    }

    @FXML
    private void sortByNameDescending() {
        sortAllRooms((room) -> room.sortByName(true));
    }

    @FXML
    private void sortByConsumptionAscending() {
        sortAllRooms((room) -> room.sortByConsumption(false));
    }

    @FXML
    private void sortByConsumptionDescending() {
        sortAllRooms((room) -> room.sortByConsumption(true));
    }
    //Методи для пошуку
    @FXML
    private void filterTree() {
        String criteria = searchField.getText().trim();

        if (criteria.isEmpty()) {
            treeView.setRoot(buildHomeTree(rooms));
            return;
        }

        TreeItem<Object> filteredRoot = new TreeItem<>("Дім");

        for (Room room : rooms) {
            TreeItem<Object> roomNode = filterRoom(room, criteria);
            if (roomNode != null) {
                filteredRoot.getChildren().add(roomNode);
            }
        }

        treeView.setRoot(filteredRoot);
        anchorPane.getChildren().clear();
    }
    @FXML
    public void setSearchByName(){
        setSearchChoice(0);
    }
    @FXML
    public void setSearchByType(){
        setSearchChoice(1);
    }
    @FXML
    public void setSearchByStatus(){
        setSearchChoice(2);
    }

    private TreeItem<Object> filterRoom(Room room, String criteria) {
        TreeItem<Object> roomNode = new TreeItem<>(room);
        ArrayList<Appliance> found = new ArrayList<>();

        try {
            switch (searchChoice) {
                case 0: // Пошук за іменем
                    found.addAll(room.find(criteria));
                    break;

                case 1: // Пошук за типом
                    ApplianceType type = fromTitle(criteria);
                    found.addAll(room.find(type));
                    break;

                case 2: // Пошук за станом
                    boolean on = Boolean.parseBoolean(criteria.toLowerCase());
                    found.addAll(room.find(on));
                    break;

                default:
                    System.out.println("Невідомий режим пошуку: " + searchChoice);
            }
        } catch (Exception e) {
            System.out.println("Помилка при пошуку: " + e.getMessage());
        }

        // Додати знайдені прилади як дочірні елементи
        for (Appliance appliance : found) {
            roomNode.getChildren().add(new TreeItem<>(appliance));
        }

        // Рекурсивно перевірити розширення
        for (Room extension : room.getExtensions()) {
            TreeItem<Object> child = filterRoom(extension, criteria);
            if (child != null) {
                roomNode.getChildren().add(child);
            }
        }

        // Повернути кімнату, тільки якщо є знайдені прилади або хоча б одна підкімната не пуста
        return roomNode.getChildren().isEmpty() ? null : roomNode;
    }
    private static ApplianceType fromTitle(String title) {
        for (ApplianceType type : ApplianceType.values()) {
            if (type.toString().equalsIgnoreCase(title.trim())) {
                return type;
            }
        }
        throw new IllegalArgumentException("Невідомий тип пристрою: " + title);
    }
    //методи для додавання Appliance
    @FXML
    private void addNewKettle(){
        logger.info("Додавання нового чайника");
        try {
            Appliance appliance = ApplianceDialog.show(selectedRoom,ApplianceType.Kettle);
            if (appliance!=null) {
                addApplianceToTreeView(selectedRoom,appliance);
            }
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Критична помилка під час додавання нового чайника", e);
        }
    }
    @FXML
    private void addNewTelevision(){
        logger.info("Додавання нового телевізора");
        try {
            Appliance appliance = ApplianceDialog.show(selectedRoom,ApplianceType.Television);
            if (appliance!=null) {
                addApplianceToTreeView(selectedRoom,appliance);
            }
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Критична помилка під час додавання нового телевізора", e);
        }
    }
    @FXML
    private void addNewWashingMachine(){
        logger.info("Додавання нової пральної машини");
        try {
            Appliance appliance = ApplianceDialog.show(selectedRoom,ApplianceType.WashingMachine);
            if (appliance!=null) {
                addApplianceToTreeView(selectedRoom,appliance);
            }
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Критична помилка під час додавання нової пральної машини", e);
        }
    }
    @FXML
    private void addNewLamp(){
        logger.info("Додавання нової лампи");
        try {
            Appliance appliance = ApplianceDialog.show(selectedRoom,ApplianceType.Lamp);
            if (appliance!=null) {
                addApplianceToTreeView(selectedRoom,appliance);
            }
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Критична помилка під час додавання нової лампи", e);
        }
    }
    @FXML
    private void addNewRobotVacuum(){
        logger.info("Додавання нового робота пилосмока");
        try {
            Appliance appliance = ApplianceDialog.show(selectedRoom,ApplianceType.RobotVacuum);
            if (appliance!=null) {
                addApplianceToTreeView(selectedRoom,appliance);
            }
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Критична помилка під час додавання нового робота пилосмока", e);
        }
    }

    public void addApplianceToTreeView(Room room, Appliance appliance) {
        TreeItem<Object> root = treeView.getRoot();
        if (root == null) return;

        TreeItem<Object> roomItem = findRoomItem(root, room);
        if (roomItem != null) {
            TreeItem<Object> newApplianceItem = new TreeItem<>(appliance);
            roomItem.getChildren().add(newApplianceItem);
            roomItem.setExpanded(true); // Щоб одразу показати новий прилад
        }
    }

    private TreeItem<Object> findRoomItem(TreeItem<Object> current, Room targetRoom) {
        if (current.getValue() instanceof Room && current.getValue().equals(targetRoom)) {
            return current;
        }
        for (TreeItem<Object> child : current.getChildren()) {
            TreeItem<Object> result = findRoomItem(child, targetRoom);
            if (result != null) {
                return result;
            }
        }
        return null;
    }
    //Методи для додавання Room
    @FXML
    private void addNewRoom(){
        logger.info("Додавання нової кімнати чи подовжувача");
        try {
            Room newRoom = RoomDialog.showRoomDialog(selectedRoom);
            if(selectedRoom==null){
                rooms.add(newRoom);
            }
            treeView.setRoot(buildHomeTree(rooms));
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Критична помилка під час додавання нової кімнати чи подовжувача", e);
        }
    }
    //Метод для видалення Room
    private void deleteRoom(Room roomToDelete) {
        logger.info("Видалення нової кімнати чи подовжувача");
        try {
            // Якщо це основна кімната — видаляємо з головного списку
            if (rooms.contains(roomToDelete)) {
                rooms.remove(roomToDelete);
                return;
            }

            // Інакше рекурсивно шукаємо і видаляємо з extensions
            for (Room parentRoom : rooms) {
                if (removeRoomRecursive(parentRoom, roomToDelete)) {
                    return;
                }
            }
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Критична помилка під час видалення кімнати чи подовжувача", e);
        }
    }

    private boolean removeRoomRecursive(Room parent, Room target) {
        if (parent.getExtensions().contains(target)) {
            parent.getExtensions().remove(target);
            return true;
        }

        for (Room extension : parent.getExtensions()) {
            if (removeRoomRecursive(extension, target)) {
                return true;
            }
        }

        return false;
    }

}