package javaScriptExecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScriptExe_01 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		//for sendkeys
		WebElement element = driver.findElement(By.xpath("//input[@id='name']"));
		WebElement ele2 = driver.findElement(By.xpath("//input[@id='email']"));
		js.executeScript("arguments[0].setAttribute('value','RASIK')",element);
		js.executeScript("arguments[0].setAttribute('value','rasik@gmail.com')",ele2);
		js.executeScript("document.getElementById('phone').value='76898898'");
		js.executeScript("document.getElementById('textarea').value='At post Tise'");
		js.executeScript("arguments[0].setAttribute('value','rohan')",element);
		js.executeScript("arguments[0].setAttribute('value','rajat')",element);
		
		//for click()
		WebElement radio = driver.findElement(By.xpath("//input[@id='male']"));
		js.executeScript("arguments[0].click()",radio);
		js.executeScript("arguments[0].click()",radio); 
		
		WebElement checkbox = driver.findElement(By.xpath("//input[@id='monday']"));
		js.executeScript("arguments[0].click()",checkbox);
		
		js.executeScript("document.getElementById('wednesday').click()");
		js.executeScript("document.getElementById('wednesday').click()");	

	}

}
