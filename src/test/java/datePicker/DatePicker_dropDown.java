package datePicker;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DatePicker_dropDown {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(20,TimeUnit.SECONDS);
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
		//driver.findElement(By.xpath("//input[@id='txtDate']")).sendKeys("12/10/2009");
		//Date variable
		String date = "12";
		
		//click on datepicker
		driver.findElement(By.xpath("//input[@id='txtDate']")).click();
		
		//For month
		WebElement month = driver.findElement(By.xpath("//select[@class='ui-datepicker-month']"));
		Select mMonth = new Select(month);
		mMonth.selectByIndex(6);
		//mMonth.selectByValue("4");
		
		//For year
		WebElement year = driver.findElement(By.xpath("//select[@class='ui-datepicker-year']"));
		Select yYear = new Select(year);
		yYear.selectByIndex(8);
		//yYear.selectByValue("2014");
		
		//For date
		List<WebElement> Dates= driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td/a"));

		for(WebElement dt : Dates)
		{
			if(dt.getText().equalsIgnoreCase(date))
			{
				dt.click();
			}
			
		}
	}

}
