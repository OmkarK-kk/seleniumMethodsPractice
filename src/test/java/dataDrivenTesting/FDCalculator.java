package dataDrivenTesting;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

public class FDCalculator {

	public static void main(String[] args) throws IOException, InterruptedException {
		ChromeOptions option = new ChromeOptions();
		option.addArguments("--incognito");
		WebDriver driver = new ChromeDriver(option);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.moneycontrol.com/fixed-income/calculator/state-bank-of-india/fixed-deposit-calculator-SBI-BSB001.html");
		
		Thread.sleep(2000);
		String filePath = System.getProperty("user.dir")+"\\TestData\\RateCalculation.xlsx";
		
		int rows = ExcelUtils.getRowCount(filePath, "Sheet1");
		
		for(int r=1; r<=rows; r++)
		{
			//1. Read data from excel
			String pric = ExcelUtils.getCellData(filePath, "Sheet1", r, 0);
			String rateOfInterest = ExcelUtils.getCellData(filePath, "Sheet1", r, 1);
			String per1 = ExcelUtils.getCellData(filePath, "Sheet1", r, 2);
			String per2 = ExcelUtils.getCellData(filePath, "Sheet1", r, 3);
			String freq = ExcelUtils.getCellData(filePath, "Sheet1", r, 4);
			String mValue = ExcelUtils.getCellData(filePath, "Sheet1", r, 5);
			
			driver.findElement(By.xpath("//button[@id='wzrk-cancel']")).click();
			//2. Pass above data into application
			driver.findElement(By.xpath("//input[@id='principal']")).sendKeys(pric);
			driver.findElement(By.xpath("//input[@id='interest']")).sendKeys(rateOfInterest);
			driver.findElement(By.xpath("//input[@id='tenure']")).sendKeys(per1);
			
			WebElement period = driver.findElement(By.xpath("//select[@id='tenurePeriod']"));
			Select perdrp = new Select(period);
			perdrp.selectByVisibleText(per2);
			
			WebElement frequency = driver.findElement(By.xpath("//select[@id='frequency']"));
			Select fredrp = new Select(frequency);
			fredrp.selectByVisibleText(freq);
			
			driver.findElement(By.xpath("//a[@onclick='return getfdMatVal(this);']//img")).click();  //click on calculate
			
			//Validation
			String aValue = driver.findElement(By.xpath("//span[@id='resp_matval']//strong")).getText();
			
			if(Double.parseDouble(mValue)==Double.parseDouble(aValue))
			{
				System.out.println("Test passed");
				ExcelUtils.setCellData(filePath, "Sheet1", r,7, "Passed");
				ExcelUtils.fillGreenColor(filePath, "Sheet1", r, 7);	
			}
			else
			{
				System.out.println("Test failed");
				ExcelUtils.setCellData(filePath, "Sheet1", r,7, "Failed");
				ExcelUtils.fillRedColor(filePath, "Sheet1", r, 7);
			}
			
			driver.findElement(By.xpath("//a[@onclick='javascript:reset_fdcalcfrm();']//img")).click();  //for clear
		}
		driver.quit();
	}

}
