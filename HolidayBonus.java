public class HolidayBonus extends Object {

    private static final double HIGH_BONUS = 5000.0;
    private static final double LOW_BONUS = 1000.0;
    private static final double OTHER_BONUS = 2000.0;

    public HolidayBonus() {
    }

    public static double[] calculateHolidayBonus(double[][] data) {
        int rows = data.length;
        double[] bonuses = new double[rows];

        int maxCols = 0;
        for (int r = 0; r < rows; r++) {
            if (data[r].length > maxCols) {
                maxCols = data[r].length;
            }
        }

        for (int col = 0; col < maxCols; col++) {
            int highestIndex = -1;
            int lowestIndex = -1;

            for (int row = 0; row < rows; row++) {
                if (col < data[row].length) {
                    double value = data[row][col];
                    if (value > 0) {
                        if (highestIndex == -1 || value > data[highestIndex][col]) {
                            highestIndex = row;
                        }
                        if (lowestIndex == -1 || value < data[lowestIndex][col]) {
                            lowestIndex = row;
                        }
                    }
                }
            }

            if (highestIndex == -1) {
                continue;
            }

            if (highestIndex == lowestIndex) {
                bonuses[highestIndex] += HIGH_BONUS;
            } else {
                bonuses[highestIndex] += HIGH_BONUS;
                bonuses[lowestIndex] += LOW_BONUS;

                for (int row = 0; row < rows; row++) {
                    if (row != highestIndex && row != lowestIndex) {
                        if (col < data[row].length && data[row][col] > 0) {
                            bonuses[row] += OTHER_BONUS;
                        }
                    }
                }
            }
        }

        return bonuses;
    }

    public static double calculateTotalHolidayBonus(double[][] data) {
        double[] bonuses = calculateHolidayBonus(data);
        double total = 0.0;
        for (int i = 0; i < bonuses.length; i++) {
            total += bonuses[i];
        }
        return total;
    }
}
