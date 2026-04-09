package basicMethods;

import java.awt.Dimension;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class All_GetMethods {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		//Open URL
		driver.get("https://testautomationpractice.blogspot.com/");
		 
		//to get title of the page
		String title = driver.getTitle();
		System.out.println(title);
		
		//to get current page url
		String url = driver.getCurrentUrl();
		System.out.println(url);

	//	//to get page source code of the page
		String pageSource = driver.getPageSource();
	//	System.out.println(pageSource);
		
		//to get the text of an element
		String txt = driver.findElement(By.xpath("//label[text()='Name:']")).getText();
		System.out.println(txt);
		
		//to get size of an element
		org.openqa.selenium.Dimension size  = driver.findElement(By.xpath("//label[text()='Name:']")).getSize();
		System.out.println(size);
		
		//to get css vale of an element
	//	String value = driver.findElement(By.xpath("//label[text()='Name:']")).getCssValue(txt);
	//	System.out.println(value);
		
		//to get tagname
		String tag = driver.findElement(By.id("name")).getTagName();
		System.out.println(tag);
		
		//to close the current window
	//	driver.close();
		
		//to quit the browser
		driver.quit();
		
	}

}
