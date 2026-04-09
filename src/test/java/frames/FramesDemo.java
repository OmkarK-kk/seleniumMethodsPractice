package frames;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class FramesDemo {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
		
		driver.get("https://www.hyrtutorials.com/p/frames-practice.html");
		
		driver.findElement(By.xpath("//input[@id='name']")).sendKeys("okok");
		
		//switch to frame - using index
	//	driver.switchTo().frame(0);
		
		//switch to frame- using id
		driver.switchTo().frame("frm1");
		
		//switch to frame - usi
		
		WebElement course = driver.findElement(By.xpath("//select[@id='course']"));
		Select courseDD = new Select(course);
		
		courseDD.selectByVisibleText("Java");
	//	courseDD.selectByValue("java");
		
		driver.switchTo().defaultContent();
		
		//switch to frame - using webelement
		driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@id='frm2']")));
		
		driver.findElement(By.xpath("//input[@id='firstName']")).sendKeys("Odfgfhgjh");
		driver.findElement(By.xpath("//input[@id='lastName']")).sendKeys("dgfhgj");
		driver.findElement(By.xpath("//input[@id='malerb']")).click();
		driver.findElement(By.xpath("//input[@id='englishchbx']")).click();
		driver.findElement(By.xpath("//input[@id='frenchchbx']")).click();
		driver.findElement(By.xpath("//input[@id='email']")).sendKeys("fghkiolh@gmail.com");
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("OPOhghg@#");
		
		driver.switchTo().defaultContent();
		
		driver.switchTo().frame(driver.findElement(By.id("frm3")));
		driver.findElement(By.xpath("//input[@id='name']")).sendKeys("rtytuy");

	}

}
