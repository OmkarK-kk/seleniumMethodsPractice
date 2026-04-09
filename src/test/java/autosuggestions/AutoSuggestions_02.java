package autosuggestions;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutoSuggestions_02 {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://www.google.com/");
		
		driver.findElement(By.name("q")).sendKeys("selenium");
		
		List<WebElement> ele = driver.findElements(By.xpath("//ul[@role='listbox']//li//div[@role='presentation']//span"));
		System.out.println(ele.size());
		
		for(int i=0; i<ele.size(); i++)
		{
			System.out.println(ele.get(i).getText());
			
			if(ele.get(i).getText().equalsIgnoreCase("selenium interview questions"))
			{
				ele.get(i).click();
				break;
			}
		}
		

	}

}
