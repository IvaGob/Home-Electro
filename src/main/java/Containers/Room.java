package Containers;

import electricAppliances.Appliance;
import electricAppliances.ApplianceType;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

public class Room {
    private String name;
    private ArrayList<Appliance> appliances;
    private ArrayList<Room> extensions;
    public Room(String iName, Appliance[] appliancesArr, Room[] extensionsArr){
        name = iName;
        appliances = new ArrayList<Appliance>(Arrays.asList(appliancesArr));
        extensions = new ArrayList<Room>(Arrays.asList(extensionsArr));
    }
    public Room(String iName){
        name = iName;
        appliances = new ArrayList<Appliance>();
        extensions = new ArrayList<Room>();
    }
    public String getName(){
        return name;
    }
    public void setName(String iName){
        name = iName;
    }
    public void addAppliance(Appliance appliance){
        appliances.add(appliance);
    }
    public void removeAppliance(Appliance appliance){
        appliances.remove(appliance);
    }
    public ArrayList<Appliance> getAppliances(){
        return appliances;
    }
    public void addExtension(Room cord){
        extensions.add(cord);
    }
    public void removeExtension(Room cord){
        extensions.remove(cord);
    }
    public ArrayList<Room> getExtensions(){
        return extensions;
    }
    public int countAppliances(){
        int totalCount = 0;
        totalCount += appliances.size();
        for(Room extension : extensions){
            totalCount += extension.countAppliances();
        }
        return totalCount;
    }
    //
    public float calculateConsumption(){
        float totalConsumption = 0;
        if(appliances!=null){
            for(Appliance appliance : appliances){
                totalConsumption += appliance.calculateConsumption();
            }
        }
        if(extensions !=null){
            for(Room cord : extensions){
                totalConsumption += cord.calculateConsumption();
            }
        }

        return totalConsumption;
    }
    public void sortByName(boolean descending){
        if(descending){
            appliances.sort(Comparator.comparing((Appliance::getName)));
        } else{
            appliances.sort(Comparator.comparing((Appliance::getName)).reversed());
        }
        sortExtensionsByName(descending);
    }
    public void sortByConsumption(boolean descending){
        if(descending){
            appliances.sort(Comparator.comparingDouble((Appliance::calculateConsumption)));

        } else{
            appliances.sort(Comparator.comparingDouble((Appliance::calculateConsumption)).reversed());
        }
        sortExtensionsByConsumption(descending);
    }

    private void sortExtensionsByName(boolean descending) {
        if (descending) {
            extensions.sort(Comparator.comparing(Room::getName).reversed());
        } else {
            extensions.sort(Comparator.comparing(Room::getName));
        }
    }

    public void sortExtensionsByConsumption(boolean descending) {
        if (descending) {
            extensions.sort(Comparator.comparingDouble(Room::calculateConsumption).reversed());
        } else {
            extensions.sort(Comparator.comparingDouble(Room::calculateConsumption));
        }
    }

    public ArrayList<Appliance> find(String name){
        ArrayList<Appliance>foundAppliances = new ArrayList<>();
        for(Appliance appliance: appliances){
            if(appliance.getName().equals(name)){
                foundAppliances.add(appliance);
            }
        }
        return foundAppliances;
    }
    public ArrayList<Appliance> find(ApplianceType type){
        ArrayList<Appliance>foundAppliances = new ArrayList<>();
        for(Appliance appliance: appliances){
            if(appliance.getType() == type){
                foundAppliances.add(appliance);
            }
        }
        return foundAppliances;
    }
    public ArrayList<Appliance> find(boolean on){
        ArrayList<Appliance>foundAppliances = new ArrayList<>();
        for(Appliance appliance: appliances){
            if(appliance.check_is_on() == on){
                foundAppliances.add(appliance);
            }
        }
        return foundAppliances;
    }



    @Override
    public String toString() {
        return name;
    }
}
