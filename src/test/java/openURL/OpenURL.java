package openURL;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class OpenURL {

	public static void main(String[] args) throws MalformedURLException, InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(20,TimeUnit.SECONDS);
		
		//Using get command
		driver.get("https://testautomationpractice.blogspot.com/");
		
		//using navigate().to()
		Thread.sleep(2000);
		driver.navigate().to("https://tutorialsninja.com/demo/index.php");
		
		Thread.sleep(2000);
		//Using new Keyword with URL
		URL myURL = new URL("https://aaplesarkar.mahaonline.gov.in/en/Registration/Register");
		driver.navigate().to(myURL);
		
		
	}

}
