package electricAppliances;

import org.junit.jupiter.api.Test;

import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.*;

public class RobotVacuumTest {

    @Test
    public void testConstructorWithAllParams() {
        int[] start = {10, 0};
        int[] end = {12, 0};
        RobotVacuum rv = new RobotVacuum("Xiaomi", 50.0, "Xiaomi", true, start, end);
        assertEquals("Xiaomi", rv.getName());
        assertEquals(50.0, rv.getElectricity_consumption());
        assertEquals("Xiaomi", rv.getManufacturer());
        assertArrayEquals(start, rv.getStartTime());
        assertArrayEquals(end, rv.getEndTime());
    }

    @Test
    public void testConstructorWithDefaults() {
        RobotVacuum rv = new RobotVacuum("Roomba", 40.0, "iRobot", false);
        assertArrayEquals(new int[]{14, 30}, rv.getStartTime());
        assertArrayEquals(new int[]{16, 30}, rv.getEndTime());
    }

    @Test
    public void testSetAndGetStartTime() {
        RobotVacuum rv = new RobotVacuum("X", 30.0, "XCorp", false);
        int[] newStart = {9, 15};
        rv.setStartTime(newStart);
        assertArrayEquals(newStart, rv.getStartTime());
    }

    @Test
    public void testSetAndGetEndTime() {
        RobotVacuum rv = new RobotVacuum("X", 30.0, "XCorp", false);
        int[] newEnd = {11, 45};
        rv.setEndTime(newEnd);
        assertArrayEquals(newEnd, rv.getEndTime());
    }

    @Test
    public void testGetType() {
        RobotVacuum rv = new RobotVacuum("TypeBot", 60.0, "TypeCorp", true);
        assertEquals(ApplianceType.RobotVacuum, rv.getType());
    }

    @Test
    public void testCalculateConsumptionInActiveTime() {
        // Створимо тестовий підклас з перевизначеним часом
        RobotVacuum rv = new RobotVacuum("Test", 100.0, "Mock", true, new int[]{0, 0}, new int[]{23, 59});

        assertEquals(100.0, rv.calculateConsumption());
    }
    @Test
    public void testApplianceTypeToString() {
        // Створимо тестовий підклас з перевизначеним часом
        RobotVacuum rv = new RobotVacuum("Test", 100.0, "Mock", true, new int[]{0, 0}, new int[]{23, 59});

        assertEquals("робот пилосмок", rv.getType().toString());
    }

    @Test
    public void testCalculateConsumptionOutsideTime() {
        RobotVacuum rv = new RobotVacuum("Test", 100.0, "Mock", true, new int[]{0, 0}, new int[]{0, 1});

        assertEquals(0.0, rv.calculateConsumption());
    }

    @Test
    public void testCalculateConsumptionWhenOff() {
        RobotVacuum rv = new RobotVacuum("Test", 100.0, "Mock", false, new int[]{10, 0}, new int[]{12, 0}) {
            @Override
            public double calculateConsumption() {
                return check_is_on() ? 100.0 : 0.0;
            }
        };
        assertEquals(0.0, rv.calculateConsumption());
    }
}
