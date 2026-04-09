package cssSelector;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WithTagAndID {
	
	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://testautomationpractice.blogspot.com/");
		
		//with tag & ID
		//tag # id       ex. input#name
		driver.findElement(By.cssSelector("input#name")).sendKeys("Adnya");
		
		//with tagName & className
		//tagName.className      ex. input.form-control
		driver.findElement(By.cssSelector("textarea.form-control")).sendKeys("Anand Nagar");
		
		//Tag & Attribute
		//tagname[type=value]     ex. input[id=phone]
		driver.findElement(By.cssSelector("input[id=phone]")).sendKeys("67899087656");
		
		//Tag, Class & Attribute
		//tagname.className[Attribute]
		driver.findElement(By.cssSelector("input.form-control[id=email]")).sendKeys("okokok@dfg");	
	}
}
