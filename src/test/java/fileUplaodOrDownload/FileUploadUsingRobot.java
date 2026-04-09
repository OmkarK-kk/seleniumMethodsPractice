package fileUplaodOrDownload;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUploadUsingRobot {

	public static void main(String[] args) throws AWTException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://resume.naukri.com/resume-quality-score?");
		
		driver.findElement(By.xpath("//span[contains(text(),'Browse')]")).click();
		
		Robot robot = new Robot();
		
		StringSelection filePath = new StringSelection("C:\\Users\\Omkar\\Downloads\\Defect Life Cycle.pdf");
		
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(filePath, null);
		
		//CTRL+V
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		
		//To release keys
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		
		//To click on enter key
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);
		
		System.out.println("File uploaded successfully..");
		driver.quit();
	}

}
