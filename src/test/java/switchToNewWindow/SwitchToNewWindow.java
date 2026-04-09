package switchToNewWindow;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class SwitchToNewWindow {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(20,TimeUnit.SECONDS);
		
		driver.get("https://aaplesarkar.mahaonline.gov.in/en/Registration/Register");
		
		//driver.switchTo().newWindow(WindowType.WINDOW);  //Open new window
		
		driver.switchTo().newWindow(WindowType.TAB);  //Open new TAB
		driver.get("https://testautomationpractice.blogspot.com/");
		
		driver.quit();

	}

}
