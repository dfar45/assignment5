package assignment5;


import java.io.FileNotFoundException;

public class SalesAppDriver {

	public static void main(String[] args) throws FileNotFoundException {
		double[][] arr = SalesFileIO.readSalesData("salesdata.txt");
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
		System.out.println();
		for (int row = 0; row < arr.length; row++) {
			int count = 0;
			for (int col = 0; col < arr[row].length; col++) {
				count++;
			}
			System.out.println("Row "+row+" -> Department "+row+": "+count+" days of data");
		}
		SalesFileIO.writeSummary("sales_summary.txt", arr);

	}

}
