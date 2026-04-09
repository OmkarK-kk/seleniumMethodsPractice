package webTables;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaticTable {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
		//1. Find number of rows in a table
		int rows = driver.findElements(By.xpath("//table[@name='BookTable']//tr")).size();
		System.out.println("No of rows :"+rows);
		
		//Find number of columns in a table
		int cols = driver.findElements(By.xpath("//table[@name='BookTable']//th")).size();
		System.out.println("No of columns :"+cols);
		
		//Find element in a table
		String element = driver.findElement(By.xpath("//table[@name='BookTable']//tr[2]/td[2]")).getText();
		System.out.println(element);
		
		String element1 = driver.findElement(By.xpath("//table[@name='BookTable']//tr[4]/td[4]")).getText();
		System.out.println(element1);
		
		//Print bookname whose author is Mukesh
		
		/*
		 * for(int r=2; r<rows; r++) 
		 * { 
		 * String author = driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]/td[2]")).getText(); 
		 * System.out.println(author);
		 * 
		 * if(author.equals("Mukesh")) 
		 * { 
		 * String book = driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]/td[1]")).getText(); 
		 * System.out.println(book + "\t"+author); 
		 * }
		 * }
		 */
		
		//fetch all data from table
		
		System.out.println("BookName" + "\t"+ "Author"+ "\t"+ "Subject" +"\t" + "Price");
		
		for(int r=2; r<=rows; r++)
		{
			for(int c=1 ; c<=cols; c++)
			{
				String data = driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]/td["+c+"]")).getText();
				System.out.print(data +"\t");
			}
			System.out.println();
		}
	}

}
