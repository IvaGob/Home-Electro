package electricAppliances;

public enum ApplianceType {
    Kettle("чайник"),
    Lamp("лампа"),
    RobotVacuum("робот пилосмок"),
    Television("телевізор"),
    WashingMachine("пральна машина");

    private String title;
    ApplianceType(String iTittle){
        title = iTittle;
    }
    @Override
    public String toString() {
        return title;
    }

}
