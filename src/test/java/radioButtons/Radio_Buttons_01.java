package radioButtons;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Radio_Buttons_01 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
		
		//driver.get("https://www.facebook.com/");
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
		//To click on Create Account
	//	driver.findElement(By.xpath("//a[@class='_42ft _4jy0 _6lti _4jy6 _4jy2 selected _51sy']")).click();
		
		//1 way
		/*
		 * driver.findElement(By.xpath("//input[@value='1']")).click(); //Female
		 * Thread.sleep(2000);
		 * driver.findElement(By.xpath("//input[@value='2']")).click(); //Male
		 */		
		
		//Find size/list of radio buttons
		
		  List<WebElement> radio = driver.findElements(By.xpath("//input[@type='radio']"));
		  System.out.println("Total Radio Buttons : "+radio.size());
	
		 /* System.out.println(radio.get(1).isEnabled());
		 * System.out.println(radio.get(0).isDisplayed());
		 * System.out.println(radio.get(2).isSelected());
		 * 
		 * radio.get(0).click();
		 * System.out.println(radio.get(0).isSelected());
		 */
		  
		  String expResult = "Male";
		  
		  for(int i=1; i<radio.size(); i++)
		  {
			  if(radio.get(i).getText().equalsIgnoreCase(expResult))
			  {
				  radio.get(i).click();
				  System.out.println(expResult + " clicked");
				  break;
			  }
			  
		  }

	}

}
