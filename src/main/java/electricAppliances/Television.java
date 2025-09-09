package electricAppliances;

public class Television extends Appliance{
    private static final String[] channels = {"ТЕТ","ICTV","1+1","2+2","СТБ","Плюс Плюс","М1","National Geographic","Discovery"};
    private double volume;
    private int currChannel;
    public Television(String iName, double iElectricity_consumption, String iManufacturer,Boolean on,double iVolume, int iCurrChannel) {
        super(iName, iElectricity_consumption, iManufacturer,on);
        volume = iVolume;
        currChannel = iCurrChannel;
    }
    public Television(String iName, double iElectricity_consumption, String iManufacturer,Boolean on) {
        super(iName, iElectricity_consumption, iManufacturer,on);
        volume = 50;
        currChannel = 5;
    }
    public double getVolume(){
        return volume;
    }
    public void setVolume(double iVolume){
        if(iVolume>100){
            volume=100;
        } else if(iVolume<0){
            volume = 0;
        } else{
            volume = iVolume;
        }
    }
    public int getCurrChannel(){
        return currChannel;
    }
    public void setCurrChannel(int iChannel){
        if(iChannel>channels.length){
            currChannel = channels.length-1;
        } else if(iChannel<0){
            currChannel=0;
        } else {
            currChannel = iChannel;
        }
    }
    public String getCurrChannelName(){
        return channels[currChannel];
    }
    @Override
    public ApplianceType getType() {
        return ApplianceType.Television;
    }
}
