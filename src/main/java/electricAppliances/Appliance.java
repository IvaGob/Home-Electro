package electricAppliances;

public abstract class Appliance {
    private String name;
    private double electricity_consumption;
    private boolean is_on;
    private String manufacturer;
    public Appliance(String iName, double iElectricity_consumption, String iManufacturer, Boolean on){
        name = iName;
        electricity_consumption=iElectricity_consumption;
        manufacturer = iManufacturer;
        is_on = on;
    }

    public String getName() {
        return name;
    }
    public void setName(String iName){
        name = iName;
    }
    public double getElectricity_consumption() {
        return electricity_consumption;
    }
    public void setElectricity_consumption(float iConsumption){
        electricity_consumption = iConsumption;
    }
    public String getManufacturer(){
        return manufacturer;
    }
    public void setManufacturer(String iManufacturer){
        manufacturer = iManufacturer;
    }
    public boolean check_is_on() {
        return is_on;
    }
    public void turnOn(){
        is_on=true;
    }
    public void turnOff(){
        is_on=false;
    }

    public double calculateConsumption(){
        if(is_on)return electricity_consumption;
        return 0;
    }
    public abstract ApplianceType getType();

    @Override
    public String toString() {
        return name;
    }
}
