package radioButtons;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CheckBoxessss_01 {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
		//1 way
	//	driver.findElement(By.xpath("//input[@id='monday']")).click();
	//	driver.findElement(By.xpath("//input[@id='wednesday']")).click();
		
		//2 select all checkboxes
		List<WebElement> checks = driver.findElements(By.xpath("//input[@type='checkbox']"));
		System.out.println("checkboxes : " +checks.size());
		
	/*	for(int i=0; i<checks.size(); i++)
		{
			checks.get(i).click();
		}
	*/
		
		//3 Using for each loop
	/*	for(WebElement check : checks)
		{
			check.click();
		}
	*/
		
		//4 select 1st 4 checkboxes
	/*	for(int i=0; i<4; i++)
		{
			checks.get(i).click();
		}
	*/
		
		//Unselect checkboxes
		for(int i=2; i<6; i++)
		{
			checks.get(i).click();	
		}
	
	
	//for select
/*	for(int i=0; i<checks.size(); i++)
	{
		if(i==2)
		{
			continue;
		}
		if(i==4)
		{
			continue;
		}
		
		checks.get(i).click();
	}
	*/
	}

}
