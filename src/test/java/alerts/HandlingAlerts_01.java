package alerts;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingAlerts_01 {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://testautomationpractice.blogspot.com/");
		
		//1.Simple Alert
	//	driver.findElement(By.xpath("//button[@id='alertBtn']")).click();
	//	driver.switchTo().alert().accept();
		
		//To capture text
	//	Alert myAlert = driver.switchTo().alert();
	//	System.out.println(myAlert.getText());
	//	myAlert.accept();
		
		//2.Confirmation Alert
	//	driver.findElement(By.xpath("//button[@id='confirmBtn']")).click();
	//	driver.switchTo().alert().accept();
	//	driver.switchTo().alert().dismiss();
		
		//To capture text
	//	Alert cfmAlert = driver.switchTo().alert();
	//	System.out.println(cfmAlert.getText());
	//	cfmAlert.accept();
	//	cfmAlert.dismiss();
		
		//3.Prompt Alert
		driver.findElement(By.xpath("//button[@id='promptBtn']")).click();
		Alert myAlert = driver.switchTo().alert();
		myAlert.sendKeys("TTTTTTTTTTT");
		

	}

}
