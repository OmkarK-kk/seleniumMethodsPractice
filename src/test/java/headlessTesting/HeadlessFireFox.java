package headlessTesting;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class HeadlessFireFox {

	public static void main(String[] args) {
		
		FirefoxOptions option = new FirefoxOptions();
		option.addArguments("--headless=new");
		
		WebDriver driver = new FirefoxDriver(option);
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		String title = driver.getTitle();
		System.out.println(title);


	}

}
