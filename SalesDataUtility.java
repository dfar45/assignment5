package assignment5;

public class SalesDataUtility {

	public static double getTotal(double[][] data) {
		double sum = 0;
		for (int i = 0; i < data.length; i++) {
			for (int j = 0; j < data[i].length; j++) {
				sum += data[i][j];
			}
		}
		return sum;
	}
	public static double getAverage(double[][] data) {
		double sum = getTotal(data);
		double total = 0;
		for (int i = 0; i < data.length; i++) {
			for (int j = 0; j < data[i].length; j++) {
				total++;
			}
		}
		double average = sum / total;
		return average;
	}
	public static double getRowTotal(double[][] data, int row) {
		double sum = 0;
		for (int i = 0; i < data[row].length; i++) {
			sum += data[row][i];
		}
		return sum;
	}
	public static double getColumnTotal(double[][] data, int col) {
		double sum = 0;
		for (double[] row : data) {
			if (row != null && col >= 0 && col < row.length) {
				sum += row[col];
			}
		}
		return sum;
	}
	public static double getHighestInRow(double[][] data, int row) {
		double highest = 0;
		for (int i = 0; i < data[row].length; i++) {
			if (data[row][i] > highest) {
				highest = data[row][i];
			}
		}
		return highest;
	}
	public static double getLowestInRow(double[][] data, int row) {
		double lowest = data[row][0];
		for (int i = 0; i < data[row].length; i++) {
			if (data[row][i] < lowest) {
				lowest = data[row][i];
			}
		}
		return lowest;
	}
	public static double getHighestInArray(double[][] data) {
		double highest = 0;
		for (int i = 0; i < data.length; i++) {
			for (int j = 0; j < data[i].length; j++) {
				if (data[i][j] > highest) {
					highest = data[i][j];
				}
			}
		}
		return highest;
	}
	public static double getLowestInArray(double[][] data) {
		double lowest = data[0][0];
		for (int i = 0; i < data.length; i++) {
			for (int j = 0; j < data[i].length; j++) {
				if (data[i][j] < lowest) {
					lowest = data[i][j];
				}
			}
		}
		return lowest;
	}
	
}
