package datePicker;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Date_Picker_01_M2 {
	
	static void selectFutureDate(WebDriver driver, String year, String month, String date)
	{
		//select month& year
		while(true)
		{
			String mMonth = driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
			String yYear = driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
			
			if(mMonth.equalsIgnoreCase(month) && yYear.equalsIgnoreCase(year))
			{
				break;
			}
			
			//for next button
			driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();
		}
	}
		
	static void selectPastDate(WebDriver driver, String year, String month, String date)
		{
		//select month& year
			while(true)
				{
					String mMonth = driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
					String yYear = driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
					
					if(mMonth.equalsIgnoreCase(month) && yYear.equalsIgnoreCase(year))
					{
						break;
					}
					
					//for past button
					driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-w']")).click();	
		}
				
		//for date
		List<WebElement> Dates = driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody/tr/td/a"));
		
		/*
		 * for(WebElement dt :Dates) { if(dt.getText().equalsIgnoreCase(date)) {
		 * dt.click(); break; } }
		 */
		
		for(int i=0; i< Dates.size(); i++)
		{
			if(Dates.get(i).getText().equalsIgnoreCase(date))
			{
				Dates.get(i).click();
				break;
			}
		}
	}
	
	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(20,TimeUnit.SECONDS);
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
		driver.findElement(By.xpath("//input[@id='datepicker']")).click();
		
		//selectFutureDate(driver, "2028", "June", "19");
		selectPastDate(driver, "2020","March", "10");

	}

}
