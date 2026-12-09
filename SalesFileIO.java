package assignment5;

import java.io.File;
import java.text.*;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class SalesFileIO {

	public static double[][] readSalesData(String fileName) throws FileNotFoundException {
		File myFile = new File(fileName);
		Scanner inputFile = new Scanner(myFile);
		double[][] arr = new double[3][];
		while (inputFile.hasNext()) {
			for (int i = 0; i < arr.length; i++) {
				String str = inputFile.nextLine();
				String tokens[] = str.split(" ");
				arr[i] = new double[tokens.length];
				for (int j = 0; j < arr[i].length; j++) {
					arr[i][j] = Double.parseDouble(tokens[j]);
				}
			}
		}
		inputFile.close();
		return arr;
	}
	public static void writeSummary(String fileName, double data[][]) throws FileNotFoundException {
		PrintWriter outputFile = new PrintWriter (fileName);
		DecimalFormat myFormat = new DecimalFormat("#.00");
		String average = myFormat.format(SalesDataUtility.getAverage(data));
		outputFile.println("Total Sales: "+SalesDataUtility.getTotal(data));
		outputFile.println("Average Sale: "+average);
		outputFile.println("Highest Sale: "+SalesDataUtility.getHighestInArray(data));
		outputFile.println("Lowest sale: "+SalesDataUtility.getLowestInArray(data));
		outputFile.println("Row 0 total: "+SalesDataUtility.getRowTotal(data, 0));
		outputFile.println("Row 1 total: "+SalesDataUtility.getRowTotal(data, 1));
		outputFile.println("Row 2 total: "+SalesDataUtility.getRowTotal(data, 2));
		outputFile.println("Column 0 total: "+SalesDataUtility.getColumnTotal(data, 0));
		outputFile.println("Column 1 total: "+SalesDataUtility.getColumnTotal(data, 1));
		outputFile.println("Row 0 maximum: "+SalesDataUtility.getHighestInRow(data, 0));
		outputFile.println("Row 0 minimum: "+SalesDataUtility.getLowestInRow(data, 0));
		outputFile.println("Row 2 maximum: "+SalesDataUtility.getHighestInRow(data, 2));
		outputFile.println("Row 2 minimum: "+SalesDataUtility.getLowestInRow(data, 2));
		outputFile.close();
	}
}
