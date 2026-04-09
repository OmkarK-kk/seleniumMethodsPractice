package javaScriptExecutor;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ZoomIn_ZoomOut_01 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		js.executeScript("document.body.style.zoom ='70%'");
		Thread.sleep(2000);
		
		js.executeScript("document.body.style.zoom ='20%'");
		Thread.sleep(2000);
		
		js.executeScript("document.body.style.zoom = '50%'");
		Thread.sleep(2000);
		
		js.executeScript("document.body.style.zoom='10%'");
	}

}
