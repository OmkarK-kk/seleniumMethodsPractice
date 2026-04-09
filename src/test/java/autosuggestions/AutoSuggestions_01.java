package autosuggestions;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutoSuggestions_01 {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://www.google.com/");
		driver.findElement(By.name("q")).sendKeys("automation");
		List<WebElement> options = driver.findElements(By.xpath("//ul[@role='listbox']//li//div[@role='option']//span"));
		
		System.out.println(options.size());
		
		for(int i=0; i<options.size(); i++)
		{
			System.out.println(options.get(i).getText());
			
			if(options.get(i).getText().equalsIgnoreCase("automation meaning"))
			{
				options.get(i).click();
				break;
			}
		}

	}

}
