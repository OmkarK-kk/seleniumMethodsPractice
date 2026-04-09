package windowHandles;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowHandles {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
		driver.get("https://testautomationpractice.blogspot.com/");
		
		driver.findElement(By.xpath("//a[text()='merrymoonmary']")).click();
		
		Set<String> winHandles = driver.getWindowHandles();
		System.out.println(winHandles);
		
		//Approach 1
		List<String> winHand = new ArrayList(winHandles);  //Converting a Set to a List to maintain a specific order or access elements by their index.
		
		/*
		 * String ParentID = winHand.get(0); 
		 * String ChildID = winHand.get(1);
		 * 
		 * //switch to child window 
		 * driver.switchTo().window(ChildID);
		 * System.out.println(driver.getTitle());
		 * 
		 * //switch to parent window 
		 * driver.switchTo().window(ParentID);
		 * System.out.println(driver.getTitle());
		 */
		
		//Approach 2
		
		  for(String winHd : winHand) 
		  { 
			  String title = driver.switchTo().window(winHd).getTitle();
		  
		  if(title.equalsIgnoreCase("Automation Testing Practice"))
		  {
			  driver.switchTo().window(winHd); 
			  System.out.println(driver.getCurrentUrl());
		  } 
		 }	 
	}

}
