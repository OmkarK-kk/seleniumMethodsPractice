package cookies;

import java.util.Set;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetCookiesFromWebsite {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		
		Set<Cookie> cookie =driver.manage().getCookies();
		System.out.println(cookie.size());
		for(Cookie ck : cookie)
		{
			System.out.println(ck.getName() +":"+ ck.getValue());
		}
	

	}

}
