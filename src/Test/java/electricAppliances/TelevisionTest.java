package electricAppliances;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TelevisionTest {

    @Test
    public void testConstructorWithAllParams() {
        Television tv = new Television("Samsung TV", 150.0, "Samsung", true, 80, 2);
        assertEquals("Samsung TV", tv.getName());
        assertEquals(150.0, tv.getElectricity_consumption());
        assertEquals("Samsung", tv.getManufacturer());
        assertTrue(tv.check_is_on());
        assertEquals(80, tv.getVolume());
        assertEquals(2, tv.getCurrChannel());
        assertEquals("1+1", tv.getCurrChannelName());
    }

    @Test
    public void testConstructorWithDefaults() {
        Television tv = new Television("LG TV", 130.0, "LG", false);
        assertEquals(50, tv.getVolume());
        assertEquals(5, tv.getCurrChannel());
        assertEquals("Плюс Плюс", tv.getCurrChannelName());
    }

    @Test
    public void testSetVolumeWithinRange() {
        Television tv = new Television("TV", 100.0, "Brand", true);
        tv.setVolume(70.0);
        assertEquals(70.0, tv.getVolume());
    }

    @Test
    public void testSetVolumeTooHigh() {
        Television tv = new Television("TV", 100.0, "Brand", true);
        tv.setVolume(120.0);
        assertEquals(100.0, tv.getVolume());
    }

    @Test
    public void testSetVolumeTooLow() {
        Television tv = new Television("TV", 100.0, "Brand", true);
        tv.setVolume(-10.0);
        assertEquals(0.0, tv.getVolume());
    }

    @Test
    public void testSetCurrChannelWithinRange() {
        Television tv = new Television("TV", 100.0, "Brand", true);
        tv.setCurrChannel(3);
        assertEquals(3, tv.getCurrChannel());
        assertEquals("2+2", tv.getCurrChannelName());
    }

    @Test
    public void testSetCurrChannelTooHigh() {
        Television tv = new Television("TV", 100.0, "Brand", true);
        tv.setCurrChannel(20); // понад межу
        assertEquals(8, tv.getCurrChannel()); // останній індекс
        assertEquals("Discovery", tv.getCurrChannelName());
    }

    @Test
    public void testSetCurrChannelTooLow() {
        Television tv = new Television("TV", 100.0, "Brand", true);
        tv.setCurrChannel(-5); // менше нуля
        assertEquals(0, tv.getCurrChannel());
        assertEquals("ТЕТ", tv.getCurrChannelName());
    }

    @Test
    public void testGetType() {
        Television tv = new Television("TV", 100.0, "Brand", true);
        assertEquals(ApplianceType.Television, tv.getType());
    }
}
