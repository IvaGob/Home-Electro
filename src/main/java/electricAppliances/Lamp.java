package electricAppliances;

public class Lamp extends Appliance{
    private String color;
    private double brightness;
    public Lamp(String iName, double iElectricity_consumption, String iManufacturer,Boolean on,String iColor,double iBrightness) {
        super(iName, iElectricity_consumption, iManufacturer, on);
        color = iColor;
        brightness=iBrightness;
    }
    public Lamp(String iName, double iElectricity_consumption, String iManufacturer,Boolean on){
        super(iName, iElectricity_consumption, iManufacturer, on);
        color = "#ffffff";
        brightness=1;
    }
    public String getColor(){
        return color;
    }
    public void setColor(String iColor){
        color = iColor;
    }
    public double getBrightness(){
        return brightness;
    }
    public void setBrightness(double iBrightness){
        if(iBrightness>1){
            brightness = 1;
        } else if(iBrightness<0){
            brightness=0;
        } else{
            brightness = iBrightness;
        }
    }

    @Override
    public double calculateConsumption() {
        if(check_is_on()){
            return brightness*getElectricity_consumption();
        }
        return 0;
    }

    @Override
    public ApplianceType getType() {
        return ApplianceType.Lamp;
    }
}
