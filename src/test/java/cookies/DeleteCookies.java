package cookies;

import java.util.Set;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DeleteCookies {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.flipkart.com/");
		
		Set <Cookie> cookielist = driver.manage().getCookies();
		
		//add cookie
		Cookie cook = new Cookie("TestCookie","www.flipkart.com");
		driver.manage().addCookie(cook);
		System.out.println("Size" +cookielist.size());
			
		driver.manage().deleteCookie(cook);
		driver.manage().deleteAllCookies();    //delete all cookies
		driver.manage().deleteCookieNamed("gfh"); //delete specific cookie according to name

	}

}
