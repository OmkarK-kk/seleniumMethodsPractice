package javaScriptExecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Scrolling_01 {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
	//	js.executeScript("window.scrollBy(0,1000)");
		js.executeScript("window.scrollBy(0,1200)");
	//	System.out.println(js.executeScript("return window.pageYOffset;"));
		System.out.println(js.executeScript("return window.pageYOffset;"));
		
	//	js.executeScript("window.scrollBy(0,1200)");
	//	System.out.println(js.executeScript("return window.pageYOffset;"));
		
		//scroll by till element visible
		WebElement element1 = driver.findElement(By.xpath("//a[text()='Download Files']"));
	//	js.executeScript("arguments[0].scrollIntoView();", element1);
		js.executeScript("arguments[0].scrollIntoView()", element1);
	//	System.out.println(js.executeScript("return window.pageYOffset;"));
		
		//Method 3- scroll by till end of the page--down
		js.executeScript("window.scrollBy(0, document.body.scrollHeight)");
		js.executeScript("window.scrollBy(0, document.body.scrollHeight)");
		System.out.println(js.executeScript("return window.pageYOffset;"));
		
		//Scroll Up
		js.executeScript("window.scrollBy(0, -document.body.scrollHeight)");
		System.out.println(js.executeScript("return window.pageYOffset"));

	}
}
