package testnNG;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;


public class ParallelTestExecution {
	
	WebDriver driver;
	
	@Test
	public void verifyTitle() throws InterruptedException
	{
		driver = new ChromeDriver();
		//driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		Assert.assertEquals(driver.getTitle(), "OrangeHRM");
		
		Thread.sleep(2000);
		
		driver.quit();
	}
	
	@Test
	public void verifyLogo()
	{
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		WebElement logo= driver.findElement(By.xpath("//img[@alt='company-branding']"));
		
		Assert.assertTrue(logo.isDisplayed());
		driver.quit();
	}
	

}
