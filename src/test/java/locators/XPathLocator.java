package locators;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XPathLocator {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
		//Relative xpath
		String text = driver.findElement(By.xpath("//input[@id='name']")).getText();
		System.out.println(text);
		WebElement el1	= driver.findElement(By.xpath("(//input[@class='form-control'])[2]"));
		el1.sendKeys("omkarKadam@gmail.com");
		System.out.println(el1.getSize());
		System.out.println(el1.getTagName());
	//	driver.findElement(By.xpath("(//input[@type='text'])[3]")).sendKeys("819981181");
	//	driver.findElement(By.xpath("//textarea[@id='textarea']")).sendKeys("Tise Shindewadi");
		
		//Absolute xpath
		//driver.findElement(By.xpath("/html/body/div[4]/div[2]/div[2]/div[2]/div[2]/div[2]/div[2]/div/div[4]/div/div/div/div/div/div/div/div/div/div[2]/div/input[1]")).sendKeys("OKOK");
		//driver.findElement(By.xpath("/html/body/div[4]/div[2]/div[2]/div[2]/div[2]/div[2]/div[2]/div/div[4]/div/div/div/div/div/div/div/div/div/div[2]/div/input[2]")).sendKeys("okok@gmail.com");
	}

}
