
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public final class TwoDimRaggedArrayUtility extends Object  {

    public TwoDimRaggedArrayUtility() {
    }
    public static double[][] readFile(File file) throws FileNotFoundException{
	    String[][] tempArray = new String[10][10];
	    
	    for (int i = 0; i < 10; i++) {
	        for (int j = 0; j < 10; j++) {
	            tempArray[i][j] = null;
	        }
	    }
	    
	    Scanner scan = new Scanner(file);
	    int row = 0;
	    
	    while (scan.hasNextLine() && row < 10) {
	        String line = scan.nextLine().trim();
	        if (!line.isEmpty()) {
	            String[] tokens = line.split(" ");
	            for (int j = 0; j < tokens.length && j < 10; j++) {
	                tempArray[row][j] = tokens[j];
	            }
	            row++;
	        }
	    }
	    scan.close();
	    
	    if (row == 0) {
	        return null;
	    }
	    
	    double[][] data = new double[row][];
	    
	    for (int i = 0; i < row; i++) {
	        int colCount = 0;
	        for (int j = 0; j < 10; j++) {
	            if (tempArray[i][j] != null) {
	                colCount++;
	            }
	        }
	        
	        data[i] = new double[colCount];
	        
	        for (int j = 0; j < colCount; j++) {
	            data[i][j] = Double.parseDouble(tempArray[i][j]);
	        }
	    }
	    
	    return data;
	}
	public static void writeToFile(double[][] data, File outputFile) throws FileNotFoundException {
	    PrintWriter file = new PrintWriter(outputFile);
	    
	    for (int i = 0; i < data.length; i++) {
	    	
	        for (int j = 0; j < data[i].length; j++) {
	        	
	        	file.print(data[i][j]);
	            if (j < data[i].length - 1) {
	            	file.print(" ");
	            }
	        }
	        file.println();
	    }
	    
	    file.close();
	}
	
    /*public static double[][] readFile(File file) throws FileNotFoundException {
        final int MAX_ROWS = 10;
        final int MAX_COLS = 10;

        String[][] temp = new String[MAX_ROWS][MAX_COLS];

        Scanner fileScanner = new Scanner(file);
        int row = 0;

        while (fileScanner.hasNextLine() && row < MAX_ROWS) {
            String line = fileScanner.nextLine().trim();
            if (line.length() == 0) {
                continue;
            }

            Scanner lineScanner = new Scanner(line);
            int col = 0;
            while (lineScanner.hasNext() && col < MAX_COLS) {
                temp[row][col] = lineScanner.next();
                col++;
            }
            lineScanner.close();
            row++;
        }
        fileScanner.close();

        int rowCount = row;
        if (rowCount == 0) {
            return null;
        }

        double[][] data = new double[rowCount][];

        for (int r = 0; r < rowCount; r++) {
            int colCount = 0;
            while (colCount < MAX_COLS && temp[r][colCount] != null) {
                colCount++;
            }

            data[r] = new double[colCount];

            for (int c = 0; c < colCount; c++) {
                data[r][c] = Double.parseDouble(temp[r][c]);
            }
        }

        return data;
    }

    public static void writeToFile(double[][] data, File outputFile)
            throws FileNotFoundException {

        PrintWriter out = new PrintWriter(outputFile);

        for (int r = 0; r < data.length; r++) {
            for (int c = 0; c < data[r].length; c++) {
                out.print(data[r][c]);
                if (c < data[r].length - 1) {
                    out.print(" ");
                }
            }
            out.println();
        }

        out.close();
    }*/

    public static double getTotal(double[][] data) {
        double total = 0.0;
        for (int r = 0; r < data.length; r++) {
            for (int c = 0; c < data[r].length; c++) {
                total += data[r][c];
            }
        }
        return total;
    }

    public static double getAverage(double[][] data) {
        double total = 0.0;
        int count = 0;
        for (int r = 0; r < data.length; r++) {
            for (int c = 0; c < data[r].length; c++) {
                total += data[r][c];
                count++;
            }
        }
        if (count == 0) {
            return 0.0;
        }
        return total / count;
    }

    public static double getRowTotal(double[][] data, int row) {
        double total = 0.0;
        for (int c = 0; c < data[row].length; c++) {
            total += data[row][c];
        }
        return total;
    }

    public static double getColumnTotal(double[][] data, int col) {
        double total = 0.0;
        for (int r = 0; r < data.length; r++) {
            if (col < data[r].length) {
                total += data[r][col];
            }
        }
        return total;
    }

    public static double getHighestInRow(double[][] data, int row) {
        double highest = data[row][0];
        for (int i = 1; i < data[row].length; i++) {
            if (data[row][i] > highest) {
                highest = data[row][i];
            }
        }
        return highest;
    }

    public static int getHighestInRowIndex(double[][] data, int row) {
        int index = 0;
        for (int c = 1; c < data[row].length; c++) {
            if (data[row][c] > data[row][index]) {
                index = c;
            }
        }
        return index;
    }

    public static double getLowestInRow(double[][] data, int row) {
        double lowest = data[row][0];
        for (int c = 1; c < data[row].length; c++) {
            if (data[row][c] < lowest) {
                lowest = data[row][c];
            }
        }
        return lowest;
    }

    public static int getLowestInRowIndex(double[][] data, int row) {
        int index = 0;
        for (int c = 1; c < data[row].length; c++) {
            if (data[row][c] < data[row][index]) {
                index = c;
            }
        }
        return index;
    }

    public static double getHighestInColumn(double[][] data, int col) {
        int r = 0;
        while (r < data.length && col >= data[r].length) {
            r++;
        }

        double highest = data[r][col];

        for (int i = r + 1; i < data.length; i++) {
            if (col < data[i].length) {
                if (data[i][col] > highest) {
                    highest = data[i][col];
                }
            }
        }
        return highest;
    }

    public static int getHighestInColumnIndex(double[][] data, int col) {
        int rowIndex = -1;

        for (int r = 0; r < data.length; r++) {
            if (col < data[r].length) {
                rowIndex = r;
                break;
            }
        }

        for (int r = rowIndex + 1; r < data.length; r++) {
            if (col < data[r].length) {
                if (data[r][col] > data[rowIndex][col]) {
                    rowIndex = r;
                }
            }
        }
        return rowIndex;
    }

    public static double getLowestInColumn(double[][] data, int col) {
        int r = 0;
        while (r < data.length && col >= data[r].length) {
            r++;
        }

        double lowest = data[r][col];

        for (int i = r + 1; i < data.length; i++) {
            if (col < data[i].length) {
                if (data[i][col] < lowest) {
                    lowest = data[i][col];
                }
            }
        }
        return lowest;
    }

    public static int getLowestInColumnIndex(double[][] data, int col) {
        int rowIndex = -1;

        for (int r = 0; r < data.length; r++) {
            if (col < data[r].length) {
                rowIndex = r;
                break;
            }
        }

        for (int r = rowIndex + 1; r < data.length; r++) {
            if (col < data[r].length) {
                if (data[r][col] < data[rowIndex][col]) {
                    rowIndex = r;
                }
            }
        }
        return rowIndex;
    }

    public static double getHighestInArray(double[][] data) {
        double highest = data[0][0];
        for (int r = 0; r < data.length; r++) {
            for (int c = 0; c < data[r].length; c++) {
                if (data[r][c] > highest) {
                    highest = data[r][c];
                }
            }
        }
        return highest;
    }

    public static double getLowestInArray(double[][] data) {
        double lowest = data[0][0];
        for (int r = 0; r < data.length; r++) {
            for (int c = 0; c < data[r].length; c++) {
                if (data[r][c] < lowest) {
                    lowest = data[r][c];
                }
            }
        }
        return lowest;
    }
}
