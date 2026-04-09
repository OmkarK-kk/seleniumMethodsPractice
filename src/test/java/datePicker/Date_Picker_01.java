package datePicker;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Date_Picker_01 {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
	//	WebElement datePicker = driver.findElement(By.xpath("//input[@id='datepicker']"));
	//	datePicker.click();
		
		//Using sendkeys
	//	driver.findElement(By.xpath("//input[@id='datepicker']")).sendKeys("12/10/2021");
		
		//String year = "2019";   //Previous year
		String year = "2025";   //Next year
		String month = "june";
		String date = "12";
		
		//Open DatePicker
		driver.findElement(By.xpath("//input[@id='datepicker']")).click();	
		
		//select year & month
		while(true)
		{
		
		String expMonth = driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
		String exYear = driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
		
		if(expMonth.equalsIgnoreCase(month) && exYear.equalsIgnoreCase(year))
		{
			break;
		}
		
		//for /previous/next button
		//driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-w']")).click();
		
		//for next button
		driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();
		
		}
		
		//select the date
		List<WebElement> Dates= driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody/tr/td/a"));
		
		  for(int i=1; i< Dates.size();i++) 
		  {
		  if(Dates.get(i).getText().equalsIgnoreCase(date)) 
		  {
			  Dates.get(i).click();
			  break; 
		  } 
		  }
		 
		
		/*
		 * for(WebElement dt : Dates) 
		 * { 
		 * 	if(dt.getText().equalsIgnoreCase(date)) 
		 * {
		 * 	dt.click(); 
		 * 	break; 
		 * } 
		 * }
		 */
		
	}

}
