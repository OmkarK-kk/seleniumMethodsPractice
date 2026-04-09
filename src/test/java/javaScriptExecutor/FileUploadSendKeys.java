package javaScriptExecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUploadSendKeys {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://www.davidwalsh.name/demo/filereader-multiple.php");
		driver.switchTo().frame(1);
		driver.findElement(By.xpath("//input[@id='upload-file']")).sendKeys("C:\\Users\\Omkar\\Resume");

	}

}
