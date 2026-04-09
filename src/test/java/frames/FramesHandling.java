package frames;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FramesHandling {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://ui.vision/demo/webtest/frames/");
		
		//By using index 
		driver.switchTo().frame(0);
		driver.findElement(By.xpath("//input[@name='mytext1']")).sendKeys("OKOK");
		
		driver.switchTo().defaultContent();
		
		//By using webelement
		WebElement fr2 = driver.findElement(By.xpath("//frame[@src='frame_2.html']"));
		driver.switchTo().frame(fr2);
		driver.findElement(By.xpath("//input[@name='mytext2']")).sendKeys("OKOKK");
		
		driver.switchTo().defaultContent();
		
		WebElement fr3 = driver.findElement(By.xpath("//frame[@src='frame_3.html']"));
		driver.switchTo().frame(fr3);
		driver.findElement(By.xpath("//input[@name='mytext3']")).sendKeys("OKOKOK");
		driver.switchTo().frame(0);
		driver.findElement(By.xpath("//div[@class='AB7Lab Id5V1']")).click();
		driver.findElement(By.xpath("//div[@class='uHMk6b fsHoPb']")).click();

	}

}
