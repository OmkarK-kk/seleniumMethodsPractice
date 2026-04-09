package actionClassss;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class SwitchToTABorWindow {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
	//	driver.switchTo().newWindow(WindowType.WINDOW);  //Open new window
	//	driver.switchTo().newWindow(WindowType.TAB);  //Open new TAB
	//	driver.switchTo().newWindow(WindowType.TAB);
		driver.switchTo().newWindow(WindowType.WINDOW);
		driver.get("https://aaplesarkar.mahaonline.gov.in/en/Registration/Register");
		
	}

}
