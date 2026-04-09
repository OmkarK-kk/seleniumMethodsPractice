package windowHandles;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowHandless_01 {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		/*
		 * String Whandle = driver.getWindowHandle();
		 * System.out.println(Whandle);
		 */
		driver.findElement(By.xpath("//a[text()='Blogger']")).click();
		
		Set<String> Whandle = driver.getWindowHandles();
		System.out.println(Whandle);
		
		for(String w : Whandle)
		{
			String ti = driver.switchTo().window(w).getTitle();
			
			if(ti.equalsIgnoreCase("Automation"))
			{
				driver.switchTo().window(w);
				System.out.println(driver.getCurrentUrl());
			}
		}
		
	//	driver.switchTo().window("1402DE000AFCAC4D079EB886B9E8786A");
		
		List<String> wHand = new ArrayList(Whandle);
		
		/*
		 * String ParentID = wHand.get(0); 
		 * String ChildID = wHand.get(1);
		 * 
		 * driver.switchTo().window(ChildID); 
		 * System.out.println(driver.getTitle());
		 * 
		 * driver.switchTo().window(ParentID); 
		 * System.out.println(driver.getTitle());
		 */
		
		//Approach 2
		for(String wHandle : wHand)
		{
			String title = driver.switchTo().window(wHandle).getTitle();
			
			if(title.equalsIgnoreCase("Blogger.com - Create a unique and beautiful blog easily."))
			{
				driver.switchTo().window(wHandle);
				System.out.println(driver.getCurrentUrl());
			}
			
		}
		
		//Approach 3
		for(int i=0; i<=wHand.size(); i++)
		{
			String windowHandle = wHand.get(i);
			String title = driver.switchTo().window(windowHandle).getTitle();
			
			if(title.equalsIgnoreCase("Blogger.com - Create a unique and beautiful blog easily."))
			{
				driver.switchTo().window(windowHandle);
				System.out.println(driver.getCurrentUrl());
				break;
			}
		}
		
	}

}
