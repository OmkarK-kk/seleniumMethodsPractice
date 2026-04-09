package dropDownHandling;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DynamicDropdown {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		
		// 1. Type
		driver.findElement(By.id("searchBox")).sendKeys("Ind");

		// 2. Wait for suggestions
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		List<WebElement> options = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//input[@id='li']")));

		// 3. Pick the one you want
		for(WebElement opt : options) 
		{
		    if(opt.getText().trim().equalsIgnoreCase("India")) 
		    {
		        opt.click();
		        break;
		    }
		}
		
		//2nd method
		
		// Open dropdown
		driver.findElement(By.id("countryDropdown")).click();

		// Wait for options
		WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
		List<WebElement> options1 = wait1.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//div[@role='listbox']//div[@role='option']")));

		// Select value
		for(WebElement opt : options1) 
		{
		    if(opt.getText().equalsIgnoreCase("India")) 
		    {
		        opt.click();
		        break;
		    }
		}
		
		for(int i=0; i<options1.size(); i++)
		{
			String optText = options1.get(i).getText();
			
			if(optText.equalsIgnoreCase("DEV"))
			{
				options1.get(i).click();
				break;
			}
		}

	}

}
