import static org.junit.Assert.*;
import java.io.File;
import java.io.FileNotFoundException;
import org.junit.Before;
import org.junit.Test;

public class TwoDimRaggedArrayUtilityTestStudent {

    private double[][] data;

    @Before
    public void setUp() {
        data = new double[][] {
                { 1, 2, 3 },
                { 4, 5 },
                { 6, 7, 8, 9 }
        };
    }

    @Test
    public void testGetRowTotal() {
        assertEquals(6.0, TwoDimRaggedArrayUtility.getRowTotal(data, 0), 0.001);
        assertEquals(9.0, TwoDimRaggedArrayUtility.getRowTotal(data, 1), 0.001);
        assertEquals(30.0, TwoDimRaggedArrayUtility.getRowTotal(data, 2), 0.001);
    }

    @Test
    public void testGetColumnTotal() {
        assertEquals(11.0, TwoDimRaggedArrayUtility.getColumnTotal(data, 0), 0.001);
        assertEquals(14.0, TwoDimRaggedArrayUtility.getColumnTotal(data, 1), 0.001);
        assertEquals(11.0, TwoDimRaggedArrayUtility.getColumnTotal(data, 2), 0.001);
        assertEquals(9.0, TwoDimRaggedArrayUtility.getColumnTotal(data, 3), 0.001);
    }

    @Test
    public void testGetAverage() {
        assertEquals(5.0, TwoDimRaggedArrayUtility.getAverage(data), 0.001);
    }

    @Test
    public void testGetTotal() {
        assertEquals(45.0, TwoDimRaggedArrayUtility.getTotal(data), 0.001);
    }

    @Test
    public void testHighestAndLowestInRow() {
        assertEquals(3.0, TwoDimRaggedArrayUtility.getHighestInRow(data, 0), 0.001);
        assertEquals(5.0, TwoDimRaggedArrayUtility.getHighestInRow(data, 1), 0.001);
        assertEquals(9.0, TwoDimRaggedArrayUtility.getHighestInRow(data, 2), 0.001);

        assertEquals(1.0, TwoDimRaggedArrayUtility.getLowestInRow(data, 0), 0.001);
        assertEquals(4.0, TwoDimRaggedArrayUtility.getLowestInRow(data, 1), 0.001);
        assertEquals(6.0, TwoDimRaggedArrayUtility.getLowestInRow(data, 2), 0.001);
    }

    @Test
    public void testHighestAndLowestInColumn() {
        assertEquals(6.0, TwoDimRaggedArrayUtility.getHighestInColumn(data, 0), 0.001);
        assertEquals(7.0, TwoDimRaggedArrayUtility.getHighestInColumn(data, 1), 0.001);
        assertEquals(8.0, TwoDimRaggedArrayUtility.getHighestInColumn(data, 2), 0.001);

        assertEquals(1.0, TwoDimRaggedArrayUtility.getLowestInColumn(data, 0), 0.001);
        assertEquals(2.0, TwoDimRaggedArrayUtility.getLowestInColumn(data, 1), 0.001);
        assertEquals(3.0, TwoDimRaggedArrayUtility.getLowestInColumn(data, 2), 0.001);
    }

    @Test
    public void testWriteToFileAndReadFile() throws FileNotFoundException {
        double[][] original = {
                { 1.1, 2.2 },
                { 3.3 },
                { 4.4, 5.5, 6.6 }
        };

        File file = new File("studentTestFile.txt");
        TwoDimRaggedArrayUtility.writeToFile(original, file);
        double[][] loaded = TwoDimRaggedArrayUtility.readFile(file);

        assertEquals(original.length, loaded.length);
        for (int r = 0; r < original.length; r++) {
            assertEquals(original[r].length, loaded[r].length);
            for (int c = 0; c < original[r].length; c++) {
                assertEquals(original[r][c], loaded[r][c], 0.0001);
            }
        }
    }
}
