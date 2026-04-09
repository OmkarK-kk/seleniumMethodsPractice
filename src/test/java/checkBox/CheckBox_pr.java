package checkBox;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CheckBox_pr {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
		/*
		 * driver.findElement(By.id("sunday")).click();
		 * driver.findElement(By.id("friday")).click();
		 */
		
		List<WebElement> check = driver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));
		
		/*
		 * for(int i=0; i<check.size(); i++) 
		 * { 
		 * 	check.get(i).click(); 
		 * }
		 */
		for(int i=0; i<check.size(); i++)
		{
			if(check.get(i).getText().equalsIgnoreCase("Java"))
			{
				check.get(i).click();
				break;
			}
		}
		
		/*
		 * for(WebElement ch : check) 
		 * { 
		 * if(ch.getText().equalsIgnoreCase("Java"))
		 * {
		 * 		ch.click(); 
		 * }
		 * }
		 */
		
		/*
		 * for(int i=4; i<check.size(); i++) 
		 * { 
		 * 	check.get(i).click(); 
		 * }
		 * Thread.sleep(2000);
		 */
		
		//for uncheck
		/*
		 * for(int i=4 ; i<check.size(); i++) 
		 * { 
		 * 		if(check.get(i).isSelected()) 
		 * 		{
		 * 			check.get(i).click(); 
		 * 		} 
		 * }
		 */
		
		for(int i=0; i<check.size(); i++)
		{
			if(i==2)
			{
				continue;
			}
			if(i==5)
			{
				continue;
			}
			check.get(i).click();
		}

	}

}
