package webTables;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handle_StaticTable {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
		
		//Find table rows
		int rows = driver.findElements(By.xpath("//table[@name='BookTable']//tr")).size();
		System.out.println("No of Rows : "+rows);
		
		//Find table columns
		int cols = driver.findElements(By.xpath("//table[@name='BookTable']//tr[1]//th")).size();
		System.out.println("No of columns : "+cols);
		
		//Read data from specific row
		String Author = driver.findElement(By.xpath("//table[@name='BookTable']//tr[2]//td[2]")).getText();
		System.out.println("Author is : "+Author);
		
		//Read all author name
		List<WebElement> AllAuthors = driver.findElements(By.xpath("//table[@name='BookTable']//tr//td[2]"));
		
		for(int i=0; i<AllAuthors.size(); i++)
		{
			System.out.println(AllAuthors.get(i).getText());
		}
		
		//Read all Prices
		List<WebElement> Prices = driver.findElements(By.xpath("//table[@name='BookTable']//tr//td[4]"));
		
		for(WebElement price : Prices)
		{
			System.out.println(price.getText());
		}
		
		//Fetch all data
		System.out.println("BookName"+ "\t"+ "Author"+ "\t"+ "Subject"+ "\t"+ "Price");
		for(int r=2; r<=rows; r++)
		{
			for(int c=1; c<=cols; c++)
			{
				String Data = driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td["+c+"]")).getText();
				System.out.print(Data + "\t");
			}
			System.out.println();
		}
	}

}
