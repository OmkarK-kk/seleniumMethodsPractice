package brokenUrl;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrokenImages {
	
public static void main(String[] args) throws MalformedURLException, IOException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.flipkart.com/");
		
		List<WebElement> images = driver.findElements(By.tagName("img"));
		System.out.println("Total images :" +images.size());
		
		for(WebElement img : images)
		{
			String imgUrl = img.getAttribute("src");
			
			if(imgUrl==null || imgUrl.isEmpty())
			{
				System.out.println("Image src is empty");
				continue; //to skip the empty Image src
			}
			
			HttpURLConnection conn = (HttpURLConnection)(new URL(imgUrl).openConnection());
			conn.setRequestMethod("GET");
			conn.connect();
			
			if(conn.getResponseCode()>=400)
			{
				System.out.println(imgUrl+" is broken");
			}
			else
			{
				System.out.println(imgUrl+" is valid");
			}
		}

}

}
