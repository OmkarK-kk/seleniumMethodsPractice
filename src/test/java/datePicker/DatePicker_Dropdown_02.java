package datePicker;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DatePicker_Dropdown_02 {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
		String date = "20";
		String month = "May";
		String year = "2028";
		
		driver.findElement(By.xpath("//input[@name='SelectedDate']")).click();
		
		while(true)
		{
			String exMonth = driver.findElement(By.xpath("//select[@class='ui-datepicker-month']")).getText();
			String exYear = driver.findElement(By.xpath("//select[@class='ui-datepicker-year']")).getText();
			
			if(exMonth.equalsIgnoreCase(month) && exYear.equalsIgnoreCase(year))
			{
				break;
			}
			
			//for next button
			driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();
		}
		
		//select date
		List<WebElement> Dates = driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td/a"));
		
		for(WebElement dt : Dates)
		{
			if(dt.getText().equalsIgnoreCase(date))
			{
				dt.click();
				break;
			}
		}

	}

}
