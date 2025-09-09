package electricAppliances;
import java.time.LocalTime;

public class RobotVacuum extends Appliance{
    private int[] startTime = new int[2];
    private int[] endTime = new int[2];
    public RobotVacuum(String iName, double iElectricity_consumption, String iManufacturer,Boolean on,int[] iStartTime, int[] iEndTime) {
        super(iName, iElectricity_consumption, iManufacturer,on);
        startTime = iStartTime;
        endTime = iEndTime;
    }
    public RobotVacuum(String iName, double iElectricity_consumption, String iManufacturer,Boolean on) {
        super(iName, iElectricity_consumption, iManufacturer,on);
        startTime = new int[]{14,30};
        endTime = new int[] {16,30};
    }
    @Override
    public double calculateConsumption(){
        LocalTime now = LocalTime.now();
        int now_hour = now.getHour();
        int now_minute = now.getMinute();
        if(this.check_is_on()){
            if((now_hour>=startTime[0]&&now_minute>=startTime[1])&&(now_hour<=endTime[0]&&now_minute<=endTime[1])){
                return getElectricity_consumption();
            }
        }
        return 0;
    }
    public int[] getStartTime(){
        return startTime;
    }
    public void setStartTime(int[] startTimeArr){
        startTime = startTimeArr;
    }
    public int[] getEndTime(){
        return endTime;
    }
    public void setEndTime(int[] endTimeArr){
        endTime = endTimeArr;
    }
    @Override
    public ApplianceType getType() {
        return ApplianceType.RobotVacuum;
    }
}
