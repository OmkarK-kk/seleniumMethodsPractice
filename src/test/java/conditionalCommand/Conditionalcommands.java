package conditionalCommand;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Conditionalcommands {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
		driver.get("https://testautomationpractice.blogspot.com/");
		
		WebElement name= driver.findElement(By.xpath("//input[@id='name']"));
		System.out.println(name.isDisplayed());
		
		WebElement email = driver.findElement(By.xpath("//input[@id='name']"));
		System.out.println(email.isEnabled());
		
		WebElement sun = driver.findElement(By.xpath("//input[@id='sunday']"));
		System.out.println(sun.isSelected());
	}

}
