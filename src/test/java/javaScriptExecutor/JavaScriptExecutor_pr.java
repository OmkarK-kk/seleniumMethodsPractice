package javaScriptExecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScriptExecutor_pr {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
		//For sendkeys
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		WebElement name =driver.findElement(By.xpath("//input[@id='name']"));
		js.executeScript("arguments[0].setAttribute('value','swaraj')",name);
		js.executeScript("document.getElementById('email').value='omkarkk@gmail.com'");
		js.executeScript("document.getElementByName('phone').value='8989867565'");
		js.executeScript("document.getElementByClassName('Name').value='Yuop'");		
		
		//for click
	//	WebElement radio = driver.findElement(By.xpath("//input[@id='male']"));
	//	js.executeScript("arguments[0].click()",radio);
	//	js.executeScript("arguments[0].click()",radio);
		
		js.executeScript("document.getElementById('male').click()");
		js.executeScript("document.getElementByName('female').click()");
		
		//checkbox
	//	js.executeScript("document.getElementById('wednesday').click()");
		
		//scroll by till end of the page
		js.executeScript("window.scrollBy(0, document.body.scrollHeight)");
		System.out.println(js.executeScript("return window.pageYOffset"));
		
		Thread.sleep(2000);
		js.executeScript("window.scrollBy(0, -document.body.scrollHeight)");
		System.out.println(js.executeScript("return window.pageYOffset"));
	}
}
