package dropDownHandling;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Bootstrap_drpdown {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.get("https://www.w3schools.com/bootstrap/bootstrap_dropdowns.asp");
		
		driver.findElement(By.xpath("//button[@type='button']")).click();
		
		List<WebElement> dr_opt= driver.findElements(By.xpath("//ul[@class='dropdown-menu test']/li"));
		System.out.println("Size of drop :"+dr_opt.size());
		
		/*
		 * for(WebElement dr : dr_opt) 
		 * { 
		 * 		if(dr.getText().equalsIgnoreCase("CSS")) 
		 * 			{
		 *				 dr.click();
		 *				 break; 
		 *			} 
		 *	}
		 */
		
		for(int i=0; i<dr_opt.size(); i++)
		{
			if(dr_opt.get(i).getText().equalsIgnoreCase("CSS"))
			{
				dr_opt.get(i).click();
				break;
			}
		}

	}

}
