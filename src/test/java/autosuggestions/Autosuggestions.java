package autosuggestions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Autosuggestions {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.google.com/");
		driver.findElement(By.xpath("//textarea[@name='q']")).sendKeys("Automation");
		
		List <WebElement> list1 = driver.findElements(By.xpath("//ul[@role='listbox']//li//div[@role='option']//span"));
		
		System.out.println(list1.size());
		
		for(int i=0; i<=list1.size(); i++)
		{
			System.out.println(list1.get(i).getText());
			
			if(list1.get(i).getText().equalsIgnoreCase("automation testing"))
			{
				list1.get(i).click();
				
			}
		}

	}

}
