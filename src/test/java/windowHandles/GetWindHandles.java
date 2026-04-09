package windowHandles;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetWindHandles {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://testautomationpractice.blogspot.com/");
		
	//	String wHandle = driver.getWindowHandle();
	//	System.out.println(wHandle);
		
		driver.findElement(By.xpath("//a[text()='Blogger']")).click();
		Thread.sleep(2000);
	//	driver.switchTo().window(wHandle);
		
		Set<String> wHandles= driver.getWindowHandles();  //Unordered list
		System.out.println(wHandles);
		
		List<String> handles = new ArrayList(wHandles); //Ordered list
		String parent = handles.get(0);
		String child = handles.get(1);
		
		driver.switchTo().window(parent);
		Thread.sleep(2000);
		driver.switchTo().window(child);
		
	}

}
