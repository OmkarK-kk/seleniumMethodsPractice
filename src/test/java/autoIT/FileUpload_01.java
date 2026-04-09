package autoIT;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class FileUpload_01 {

	public static void main(String[] args) throws IOException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
		WebElement btnFile= driver.findElement(By.id("singleFileInput"));
		
		Actions act = new Actions(driver);
		act.moveToElement(btnFile).click().perform();
		
		Runtime.getRuntime().exec("C:\\Users\\Omkar\\OneDrive\\Desktop\\Automation Testing\\AutoIT\\Auto_0411_01.exe" + " " + "C:\\Users\\Omkar\\OneDrive\\Desktop\\CET.PNG");

	}

}
