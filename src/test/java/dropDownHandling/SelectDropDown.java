package dropDownHandling;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectDropDown {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://testautomationpractice.blogspot.com/");

		WebElement drop = driver.findElement(By.xpath("//select[@id='country']"));
		Select drp = new Select(drop);
		drp.selectByIndex(5);
		drp.selectByIndex(2);
		Thread.sleep(2000);
		
		drp.selectByValue("canada");
		drp.selectByValue("Canara");
		Thread.sleep(2000);
		
		drp.selectByVisibleText("India");
		drp.selectByVisibleText("Povara");
		
		List<WebElement> dropd = drp.getOptions();
		System.out.println("Total dropdowndowns: " +dropd.size());
		
	/*	for(int i=0; i<dropd.size(); i++)
		{
			dropd.get(i).click();
			System.out.println(dropd.get(i).getText());
		}
	*/
		
		for(WebElement dr : dropd)
		{
			dr.click();
			System.out.println(dr.getText());
		}
		
		for(int i=0; i<dropd.size(); i++)
		{
			if(dropd.get(i).getText().equalsIgnoreCase("Oman"))
			{
				dropd.get(i).click();
				break;
			}
		}
	}

}
