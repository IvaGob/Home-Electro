package Database;

import Containers.*;
import Log.AppLogger;
import com.mongodb.client.*;
import electricAppliances.*;
import org.bson.Document;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class DataBase {
    private String url;
    private MongoClient mongoClient;
    private MongoDatabase database;
    private MongoCollection<Document> collection;
    private static final Logger logger = AppLogger.getLogger();

    public DataBase(String URL){
        this.url = URL;
        this.mongoClient = MongoClients.create(url);
        this.database = mongoClient.getDatabase("AppliancesDatabase");
        this.collection = database.getCollection("Rooms");
        System.out.println("БД готова до роботи!");
    }
    //метод для закриття клієнта при завершенні
    public void close() {
        logger.info("Закриття зв'язку з БД. ");
        try {
            if (mongoClient != null) {
                mongoClient.close();
                logger.info("Зв'язок з БД успішно закрито.");
            }
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Критична помилка під час закриття зв'язку з БД.", e);
        }
    }
    public ArrayList<Room> loadAllRoomsFromDB() {
        logger.info("Завантаження кімнат з БД.");
        ArrayList<Room> rooms = new ArrayList<>();
        try{
            for (Document doc : collection.find()) {
                Room room = getRoomFromDocument(doc,false); // тут рекурсивне завантаження extension'ів
                rooms.add(room);
            }
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Критична помилка під час завантаження кімнат з БД.", e);
        }
        return rooms;
    }

    public Room getRoomFromDocument(Document doc,Boolean isExtension) {
        String name = doc.getString("name");


        // Завантаження приладів
        List<Document> appliancesDocs = doc.getList("appliances", Document.class, new ArrayList<>());
        ArrayList<Appliance> appliances = new ArrayList<>();
        for (Document applianceDoc : appliancesDocs) {
            appliances.add(getApplianceFromDocument(applianceDoc));
        }

        // Рекурсивне завантаження extensions
        List<Document> extensionsDocs = doc.getList("extensions", Document.class, new ArrayList<>());
        ArrayList<ExtensionCord> extensions = new ArrayList<>();
        for (Document extDoc : extensionsDocs) {
            extensions.add((ExtensionCord) getRoomFromDocument(extDoc,true));
        }

        Room room;
        if(isExtension){
            boolean isOn = doc.getBoolean("isOn", false);
            room = new ExtensionCord(name, new Appliance[0], new ExtensionCord[0], isOn);
        } else{
            room = new Room(name, new Appliance[0], new ExtensionCord[0]);
        }
        for (Appliance a : appliances) room.addAppliance(a);
        for (Room r : extensions) room.addExtension(r);

        return room;
    }



    public Appliance getApplianceFromDocument(Document doc) {
        String appName = doc.getString("name");
        double consumption = doc.getDouble("electricity_consumption");
        String manufacturer = doc.getString("manufacturer");
        boolean isOn = doc.getBoolean("is_on");
        String type = doc.getString("type");

        Appliance appliance = null;

        switch (type){
            case "чайник":
                double capacity = doc.getDouble("capacity");
                appliance = new Kettle(appName,consumption,manufacturer,capacity, isOn);
                return appliance;
            case "лампа":
                double brightness = doc.getDouble("brightness");
                String color = doc.getString("color");
                appliance = new Lamp(appName,consumption,manufacturer,isOn,color,brightness);
                return appliance;
            case "пральна машина":
                double washCapacity = doc.getDouble("capacity");
                String modeString = doc.getString("mode");
                WashingModes mode = WashingModes.fastClean;
                switch (modeString){
                    case "супер швидке прання":
                        mode = WashingModes.superFastClean;
                        break;
                    case "вовна":
                        mode = WashingModes.wool;
                        break;
                    case "super eco wash":
                        mode = WashingModes.superEcoWash;
                        break;
                    case "bubble soak":
                        mode = WashingModes.bubbleSoak;
                        break;
                    case "eco drum clean":
                        mode = WashingModes.ecoDrumClean;
                        break;
                    case "швидке прання":
                        mode = WashingModes.fastClean;
                        break;
                }
                appliance = new WashingMachine(appName,consumption,manufacturer,washCapacity,isOn,mode);
                break;
            case "телевізор":
                double volume = doc.getDouble("volume");
                int channel = doc.getInteger("currChannel");
                appliance = new Television(appName,consumption,manufacturer,isOn,volume,channel);
                return appliance;
            case "робот пилосмок":
                String timeString = doc.getString("startTime");
                String[] parts = timeString.split(":");
                int[] startTimeArray = new int[2];
                startTimeArray[0] = Integer.parseInt(parts[0]); // години
                startTimeArray[1] = Integer.parseInt(parts[1]); // хвилини

                timeString = doc.getString("endTime");
                parts = timeString.split(":");
                int[] endTimeArray = new int[2];
                endTimeArray[0] = Integer.parseInt(parts[0]); // години
                endTimeArray[1] = Integer.parseInt(parts[1]); // хвилини

                appliance = new RobotVacuum(appName,consumption,manufacturer,isOn,startTimeArray,endTimeArray);
                return appliance;
        }

        return appliance;
    }

    public void saveRooms(ArrayList<Room> rooms) {
        logger.info("Збереження кімнат в БД");
        try {
            List<Document> roomDocuments = new ArrayList<>();

            for (Room room : rooms) {
                roomDocuments.add(convertRoomToDocument(room));
            }

            collection.drop(); // Очистити колекцію перед збереженням (опціонально)
            collection.insertMany(roomDocuments);
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Критична помилка під час збереження кімнат в БД.", e);
        }
    }
    public Document convertRoomToDocument(Room room) {
        Document doc = new Document();
        doc.append("name", room.getName());

        // Якщо це ExtensionCord, додаємо isOn
        if (room instanceof ExtensionCord) {
            doc.append("isOn", ((ExtensionCord) room).checkIsOn());
        }
        // Прилади
        List<Document> applianceDocs = new ArrayList<>();
        for (Appliance appliance : room.getAppliances()) {
            applianceDocs.add(convertApplianceToDocument(appliance));
        }
        doc.append("appliances", applianceDocs);

        // Рекурсивно додати extensions
        List<Document> extensionDocs = new ArrayList<>();
        for (Room extension : room.getExtensions()) {
            extensionDocs.add(convertRoomToDocument(extension));
        }
        doc.append("extensions", extensionDocs);

        return doc;
    }

    private Document convertApplianceToDocument(Appliance appliance) {
        Document doc = new Document();
        doc.append("name", appliance.getName());
        doc.append("electricity_consumption", appliance.getElectricity_consumption());
        doc.append("manufacturer", appliance.getManufacturer());
        doc.append("is_on", appliance.check_is_on());

        if (appliance instanceof Kettle) {
            doc.append("type", "чайник");
            doc.append("capacity", ((Kettle) appliance).getCapacity());
        } else if (appliance instanceof Lamp) {
            doc.append("type", "лампа");
            doc.append("brightness", ((Lamp) appliance).getBrightness());
            doc.append("color", ((Lamp) appliance).getColor());
        } else if (appliance instanceof WashingMachine) {
            doc.append("type", "пральна машина");
            doc.append("capacity", ((WashingMachine) appliance).getCapacity());
            doc.append("mode", ((WashingMachine) appliance).getMode().toString());
        } else if (appliance instanceof Television) {
            doc.append("type", "телевізор");
            doc.append("volume", ((Television) appliance).getVolume());
            doc.append("currChannel", ((Television) appliance).getCurrChannel());
        } else if (appliance instanceof RobotVacuum) {
            doc.append("type", "робот пилосмок");
            int[] start = ((RobotVacuum) appliance).getStartTime();
            int[] end = ((RobotVacuum) appliance).getEndTime();
            doc.append("startTime", String.format("%02d:%02d", start[0], start[1]));
            doc.append("endTime", String.format("%02d:%02d", end[0], end[1]));
        }

        return doc;
    }
}
