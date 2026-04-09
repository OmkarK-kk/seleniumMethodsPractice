package frames;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SwitchToIframe {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://www.rediff.com/");
		
		//Switch to iframe
		driver.switchTo().frame("moneyiframe");
		
		String NSEvalue =driver.findElement(By.xpath("//span[@id='nseindex']")).getText();
		System.out.println(NSEvalue);
		
		driver.switchTo().defaultContent();  //Back to main page
		
		//find no of iframes
		int noOfFrames = driver.findElements(By.tagName("iframe")).size();
		System.out.println(noOfFrames);
		
		driver.switchTo().parentFrame(); //move to parent frame
		

	}

}
