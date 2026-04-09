package screenshots;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScreenShotFullPage {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.get("https://demo.automationtesting.in/Register.html");
		
		TakesScreenshot screenshot = (TakesScreenshot) driver;
		
	//	File sourceFile = screenshot.getScreenshotAs(OutputType.FILE);
	//	File targetFile = new File(System.getProperty("user.dir")+"\\Screenshots\\fullPage_01.png");
	//	sourceFile.renameTo(targetFile);
		
		File source = screenshot.getScreenshotAs(OutputType.FILE);
		File target = new File(System.getProperty("user.dir")+"\\Screenshots\\FPage.png");
		source.renameTo(target);
	}

}
