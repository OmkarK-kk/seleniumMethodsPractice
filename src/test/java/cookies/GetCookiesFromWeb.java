package cookies;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;

public class GetCookiesFromWeb {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://www.flipkart.com/");
		
		Set<Cookie> cookielist = driver.manage().getCookies();
		
		//size
		System.out.println("Size : " +cookielist.size());
		
		/*
		 * for(Cookie ck : cookielist) 
		 * {
		 * System.out.println(ck.getName()+" : "+ck.getValue());
		 * }
		 */
		
		//get specific cookie according to name
		//System.out.println(driver.manage().getCookieNamed("Network"));
		
		//add cookie
		Cookie cook = new Cookie("TestCookie", "www.flipkart.com");
		
		driver.manage().addCookie(cook);
		System.out.println("Size after : " +cookielist.size());
		
		//delete cookie
		driver.manage().deleteCookie(cook);
		
		//delete all cookies
		driver.manage().deleteAllCookies();
		
		//delete cookie according to name
		driver.manage().deleteCookieNamed("coo");
	}

}
