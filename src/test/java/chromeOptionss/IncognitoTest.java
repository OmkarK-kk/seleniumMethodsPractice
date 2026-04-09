package chromeOptionss;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class IncognitoTest {

	public static void main(String[] args) {
		
		ChromeOptions option = new ChromeOptions();
		option.addArguments("--Incognito");
		
		//Disable notifications
		option.addArguments("--disable-notifications");
		
		
		WebDriver driver = new ChromeDriver(option);
		driver.get("www.google.com");

	}

}
