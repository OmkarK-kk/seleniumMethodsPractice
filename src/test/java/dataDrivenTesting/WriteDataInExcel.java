package dataDrivenTesting;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WriteDataInExcel {

	public static void main(String[] args) throws IOException {
		
		FileOutputStream file = new FileOutputStream(System.getProperty("user.dir")+"\\TestData\\Test.xlsx");
		XSSFWorkbook workbook = new XSSFWorkbook();
		
		XSSFSheet sheet = workbook.createSheet("TestinData");
		
		XSSFRow row1 = sheet.createRow(0);
		row1.createCell(0).setCellValue("Automation");
		row1.createCell(1).setCellValue(67689);
		row1.createCell(2).setCellValue("JAVA");
		
		XSSFRow row2 = sheet.createRow(1);
		row2.createCell(0).setCellValue("TESTING");
		row2.createCell(1).setCellValue(45657);
		row2.createCell(2).setCellValue("PYTHON");
		
		workbook.write(file);
		workbook.close();
		file.close();
		
		System.out.println("File created..");
	}

}
