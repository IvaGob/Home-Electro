package electricAppliances;

public class Kettle extends Appliance{
    private double capacity;
    public Kettle(String iName, double iElectricity_consumption,String iManufacturer,double iCapacity,Boolean on) {
        super(iName, iElectricity_consumption,iManufacturer,on);
        capacity = iCapacity;
    }
    public Kettle(String iName, double iElectricity_consumption,String iManufacturer,Boolean on) {
        super(iName, iElectricity_consumption,iManufacturer,on);
        capacity = 2;
    }
    public double getCapacity(){
        return capacity;
    }
    public void setCapacity(double iCapacity){
        capacity = iCapacity;
    }

    @Override
    public ApplianceType getType() {
        return ApplianceType.Kettle;
    }
}
