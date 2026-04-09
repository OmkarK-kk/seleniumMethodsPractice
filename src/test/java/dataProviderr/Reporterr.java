package dataProviderr;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Reporterr {
	
	WebDriver driver;
	
	@BeforeMethod
	public void setUp()
	{
		driver = new ChromeDriver();
		Reporter.log("Browser launched");
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://www.google.com/");
		Reporter.log("URL opened");
		
	}
	
	@Test(dataProvider = "searchDataProvider")
	public void searchKeyword(String keyword)
	{
		WebElement searchbox = driver.findElement(By.name("q"));
		searchbox.sendKeys(keyword);
		
		searchbox.sendKeys(Keys.ENTER);
		Reporter.log("Enter key pressed");
	}
	
	@DataProvider(name= "searchDataProvider")
	public Object [][]  searchDataProvider()
	{
		Object[][] searchData = new Object[2][1];
		searchData[0][0] = "Taj hotel";
		Reporter.log("Taj mahal entered");
		
		searchData[1][0] = "Shivaji Maharaj";
		Reporter.log("Shivaji Maharaj entered");
		
		return searchData;
	
	}
	
	@AfterMethod
	public void tearDown()
	{
		driver.quit();
	}
	
	

}
