package webTables;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Static_WebTable {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
		//Find no of rows
		int rows = driver.findElements(By.xpath("//table[@name='BookTable']//tr")).size();
		//int rows = driver.findElements(By.tagName("tr")).size();
		System.out.println("No of rows :" +rows);
		
		//Find no. of columns
		int cols = driver.findElements(By.xpath("//table[@name='BookTable']//tr[1]/th")).size();
		//int cols = driver.findElements(By.tagName("th")).size(); 
		System.out.println("No of columns : "+cols);
		
		//3. Read data from specific row and column (4th row & 2nd col)
		String Author= driver.findElement(By.xpath("//table[@name='BookTable']//tr[2]/td[2]")).getText();
		System.out.println(Author);
		
		String BookName = driver.findElement(By.xpath("//table[@name='BookTable']//tr[5]/td[1]")).getText();
		System.out.println(BookName);
		
		//4. fetch all data from table
		
		  System.out.println("BookName" + "\t" +"Author" +"\t" + "Subject" +"\t"+ "Price"); 
		  for(int r=2; r<=rows; r++) 
		  { 
			  for(int c=1; c<=cols; c++) 
			  { 
				  String AllData = driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]/td["+c+"]")).getText();
				  System.out.print(AllData +"\t"); 
			  } 
			  
			  System.out.println(); 
		  }
		 
		
		//5. Print bookname whose author is Amit
		
		for(int r=2; r<=rows; r++)
		{
			String author= driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]/td[2]")).getText();
			//System.out.println(author);
			
			if(author.equalsIgnoreCase("Amit"))
			{
				String Book = driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]/td[1]")).getText();
				System.out.println(Book + "\t"+ author);
			}
		}
		
		//6.Find total price of all the books
		
		int total = 0;
		for(int r=2; r<=rows; r++)
		{
			String Price= driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]/td[4]")).getText();
			total = total + Integer.parseInt(Price);
		}
		System.out.println("Total price is : " + total);
	}
}
