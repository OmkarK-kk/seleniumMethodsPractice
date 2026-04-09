package dataDrivenTesting;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WriteDynamicData {

	public static void main(String[] args) throws IOException {
		
		FileOutputStream file = new FileOutputStream(System.getProperty("user.dir")+ "\\TestData\\DynamicData.xlsx");
		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.createSheet("DynaData");
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter how many Rows u want : ");
		int noOfrows = sc.nextInt();
		
		System.out.println("Enter how many Columns u want : ");
		int noOfCells = sc.nextInt();
		
		for(int r=0; r<=noOfrows; r++)
		{
			XSSFRow currentRow = sheet.createRow(r);
			
			for(int c=0; c<noOfCells; c++)
			{
				XSSFCell cell = currentRow.createCell(c);
				cell.setCellValue(sc.next());
			}
		}
		workbook.write(file);
		workbook.close();
		file.close();
		
		System.out.println("File is created....");

	}

}
