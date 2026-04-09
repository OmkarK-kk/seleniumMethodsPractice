package dataDrivenTesting;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WritingInExcelFile {

	public static void main(String[] args) throws IOException {
		
		FileOutputStream file = new FileOutputStream(System.getProperty("user.dir")+"\\TestData\\myFile.xlsx");
		
		XSSFWorkbook workbook = new XSSFWorkbook();
		
		XSSFSheet sheet = workbook.createSheet("Data1");
		
		XSSFRow row1 = sheet.createRow(0);
		row1.createCell(0).setCellValue("Java");
		row1.createCell(1).setCellValue(1212);
		row1.createCell(2).setCellValue("Automation");
		
		XSSFRow row2 = sheet.createRow(1);
		row2.createCell(0).setCellValue("Python");
		row2.createCell(1).setCellValue(788);
		row2.createCell(2).setCellValue("Testing");
		
		XSSFRow row3 = sheet.createRow(2);
		row3.createCell(0).setCellValue("C++");
		row3.createCell(1).setCellValue(8910);
		row3.createCell(2).setCellValue("Developing");
		
		XSSFRow row4 = sheet.createRow(3);
		row4.createCell(0).setCellValue("SQL");
		row4.createCell(1).setCellValue(788);
		row4.createCell(2).setCellValue("Database");
		
		workbook.write(file);
		workbook.close();
		file.close();
		
		System.out.println("File is created....");
	}

}
