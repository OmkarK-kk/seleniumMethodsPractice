package findElement;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindElements_001 {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(-5));
		driver.get("https://testautomationpractice.blogspot.com/");
		
		driver.findElement(By.xpath("//input[@id='name']")).sendKeys("Rakesh");
		driver.findElement(By.xpath("//tagname[@id='u97']")).sendKeys("ghjhk");
		
		List<WebElement> check= driver.findElements(By.xpath("//input[@type='checkbox']"));
		System.out.println(check);
		 
		for(int i=0; i<check.size(); i++)
		{
			if(check.get(i).getText().equalsIgnoreCase("Java"))
			{
				check.get(i).click();
				break;
			}
		}

	}

}
