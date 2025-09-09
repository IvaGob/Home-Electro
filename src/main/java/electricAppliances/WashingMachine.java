package electricAppliances;

public class WashingMachine extends Appliance{
    private double capacity;
    private WashingModes mode;
    public WashingMachine(String iName, double iElectricity_consumption, String iManufacturer,double iCapacity, Boolean on,WashingModes iMode) {
        super(iName, iElectricity_consumption, iManufacturer,on);
        capacity = iCapacity;
        mode = iMode;
    }
    public WashingMachine(String iName, double iElectricity_consumption, String iManufacturer, Boolean on) {
        super(iName, iElectricity_consumption, iManufacturer,on);
        capacity = 5;
        mode = WashingModes.fastClean;
    }
    public double getCapacity(){
        return capacity;
    }
    public void setCapacity(double iCapacity){
        capacity = iCapacity;
    }
    public String getModeString(){
        return mode.toString();
    }
    public WashingModes getMode(){
        return mode;
    }
    public void setMode(WashingModes iMode){
        mode = iMode;
    }
    public void setMode(String modeString){
        switch (modeString){
            case "швидке прання":
                mode = WashingModes.fastClean;
                break;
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
        }
    }

    @Override
    public ApplianceType getType() {
        return ApplianceType.WashingMachine;
    }
}
