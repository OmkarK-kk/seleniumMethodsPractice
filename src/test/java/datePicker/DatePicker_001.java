package datePicker;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DatePicker_001 {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
	//	driver.findElement(By.xpath("//input[@id='datepicker']")).sendKeys("12/10/2000");
		
		String year = "2040";
		String month = "August";
		String date = "11";
		
		//open datepicker
		driver.findElement(By.xpath("//input[@id='datepicker']")).click();
		
		while(true)
		{
		String exMonth = driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
		String exYear = driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
		
		if(month.equalsIgnoreCase(exMonth) && year.equalsIgnoreCase(exYear))
		{
			break;
		}
		
		//for next button
		driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();

		}
		
		//select the date
		List<WebElement> dates = driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td/a"));
		
		/*
		 * for(int i=1; i<dates.size(); i++) 
		 * {
		 * 	if(dates.get(i).getText().equalsIgnoreCase(date)) 
		 * 	{ 
		 * 		dates.get(i).click();
		 * 		break; 
		 * 	}
		 * }
		 */
		
		for(WebElement dt : dates)
		{
			if(dt.getText().equalsIgnoreCase(date))
			{
				dt.click();
				break;
			}
		}
	}

}
