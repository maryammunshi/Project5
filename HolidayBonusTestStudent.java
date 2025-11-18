import static org.junit.Assert.*;

import org.junit.Test;

public class HolidayBonusTestStudent {

    @Test
    public void testCalculateHolidayBonusSimple() {
        double[][] sales = {
                { 1.0, 2.0, 3.0 },
                { 4.0, 0.0, 6.0 },
                { -1.0, 5.0, 0.0 }
        };

        double[] bonuses = HolidayBonus.calculateHolidayBonus(sales);

        assertEquals(3, bonuses.length);

        assertEquals(3000.0, bonuses[0], 0.001); 
        assertEquals(10000.0, bonuses[1], 0.001); 
        assertEquals(5000.0, bonuses[2], 0.001); 
    }

    @Test
    public void testCalculateHolidayBonusWithOtherBonus() {
        double[][] sales = {
                { 5.0, 1.0 },   
                { 2.0, 2.0 },   
                { 0.0, 3.0 }    
        };

        double[] bonuses = HolidayBonus.calculateHolidayBonus(sales);

        assertEquals(3, bonuses.length);

        
        assertEquals(6000.0, bonuses[0], 0.001);
        assertEquals(3000.0, bonuses[1], 0.001);
        assertEquals(5000.0, bonuses[2], 0.001);
    }

    @Test
    public void testCalculateHolidayBonusSinglePositiveInCategory() {
        double[][] sales = {
                { 0.0, 0.0, 0.0 },
                { 10.0, 0.0, 0.0 },
                { -5.0, 0.0, 0.0 }
        };

        double[] bonuses = HolidayBonus.calculateHolidayBonus(sales);

        assertEquals(0.0, bonuses[0], 0.001);
        assertEquals(5000.0, bonuses[1], 0.001); 
        assertEquals(0.0, bonuses[2], 0.001);
    }

    @Test
    public void testCalculateTotalHolidayBonus() {
        double[][] sales = {
                { 5.0, 1.0 },
                { 2.0, 2.0 },
                { 0.0, 3.0 }
        };

        double[] bonuses = HolidayBonus.calculateHolidayBonus(sales);
        double expectedTotal = bonuses[0] + bonuses[1] + bonuses[2];

        double total = HolidayBonus.calculateTotalHolidayBonus(sales);

        assertEquals(expectedTotal, total, 0.001);
    }
}

