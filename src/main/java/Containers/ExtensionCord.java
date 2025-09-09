package Containers;

import electricAppliances.Appliance;

import java.util.ArrayList;
import java.util.Arrays;

public class ExtensionCord extends Room{
    private boolean isOn;

    public ExtensionCord(String iName, Appliance[] appliancesArr, Room[] cordsArr,Boolean is_on) {
        super(iName, appliancesArr, cordsArr);
        isOn = true;
    }

    @Override
    public float calculateConsumption() {
        return isOn?super.calculateConsumption():0;
    }

    public boolean checkIsOn(){
        return isOn;
    }
    public void turnOn(){
        isOn=true;
    }
    public void turnOff(){
        isOn=false;
    }
    public void turnOffAllAppliances(){
        for(Appliance appliance : getAppliances()){
            appliance.turnOff();
        }
    }
    public void turnOnAllAppliances(){
        for(Appliance appliance : getAppliances()){
            appliance.turnOn();
        }
    }
}
