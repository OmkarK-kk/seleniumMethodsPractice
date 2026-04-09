package javaScriptExecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavScriptExe01 {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demo.automationtesting.in/Register.html");
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		//Sendkeys
		WebElement fname = driver.findElement(By.xpath("//input[@placeholder='First Name']"));
		js.executeScript("arguments[0].setAttribute('value','omkar')", fname);
		js.executeScript("arguments[0].setAttribute('value','kadam')",fname);
		
		WebElement email = driver.findElement(By.xpath("//input[@type='email']"));
		js.executeScript("arguments[0].setAttribute('value','omkar@gmail.com')",email);
		
		WebElement cr = driver.findElement(By.xpath("//input[@id='checkbox1']"));
		js.executeScript("arguments[0].click()", cr);
		
		js.executeScript("document.getElementById('checkbox2').click()");
		js.executeScript("document.getElementByName('inhgs').click()");
		
		//scrolling
		js.executeScript("window.scrollBy(0,2000)");
		System.out.println(js.executeScript("return window.pageYOffset;"));
	
	}
}
