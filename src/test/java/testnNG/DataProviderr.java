package testnNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderr {
	
	@DataProvider(name="searchDataSet")
	public Object[][] searchData()
	{
		Object[][] searchKey = new Object[3][2];
		
		searchKey[0][0] ="Mumbai";
		searchKey[0][1] ="CSMT";
		
		searchKey[1][0] ="MP";
		searchKey[1][1] ="Ujjain";
		
		searchKey[2][0] ="Delhi";
		searchKey[2][1] ="Qutub minar";
		
		return searchKey;
	}
	
	@Test(dataProvider = "searchDataSet")
	public void GoogleSearch(String city, String Famous)
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		 WebElement search = driver.findElement(By.xpath("//textarea[@name='q']"));
		 
		 search.sendKeys(city + " " + Famous);
		 
		 driver.findElement(By.xpath("(//input[@name='btnK'])[2]")).submit();
		 
	}

}
