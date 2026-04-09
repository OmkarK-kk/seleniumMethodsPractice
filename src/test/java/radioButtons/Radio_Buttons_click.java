package radioButtons;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Radio_Buttons_click {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
		//1 method
	//	driver.findElement(By.xpath("//input[@id='male']")).click();
		Boolean bl =driver.findElement(By.xpath("//input[@id='male']")).isDisplayed();
		Boolean bl2=driver.findElement(By.xpath("//input[@id='male']")).isEnabled();
		Boolean bl3=driver.findElement(By.xpath("//input[@id='male']")).isSelected();
		System.out.println(bl);
		System.out.println(bl2);
		System.out.println(bl3);
		/*
		 * if(bl3==false) 
		 * { 
		 * 	driver.findElement(By.xpath("//input[@id='male']")).click();
		 * } 
		 * else 
		 * {
		 *  System.out.println("Not selected"); 
		 * }
		 */
		
		//Find list of radio buttons
		List<WebElement> radios = driver.findElements(By.xpath("//input[@type='radio']"));
		System.out.println("size of radio :" +radios.size());
		
		/*
		 * System.out.println(radios.get(0).isDisplayed());
		 * System.out.println(radios.get(1).isEnabled());
		 * System.out.println(radios.get(0).isSelected());
		 * 
		 * radios.get(1).click(); 
		 * System.out.println(radios.get(1).isSelected());
		 */
		
		String expMethod  = "Female";
		for(int i=1; i<radios.size(); i++)
		{
			if(radios.get(i).getText().equalsIgnoreCase(expMethod))
			{
				Thread.sleep(2000);
				radios.get(i).click();
				System.out.println(expMethod +" clicked");
				break;
			}
		}

	}

}
