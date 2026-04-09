package fileUpload;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUploadUsingRobot {

    public static void main(String[] args) throws AWTException, InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

        driver.get("https://blueimp.github.io/jQuery-File-Upload/");

        // Click upload button to open OS dialog
		
		  WebElement filep= driver.findElement(By.xpath("//input[@name='files[]']"));
		  
		  JavascriptExecutor js =(JavascriptExecutor) driver;
		  js.executeScript("arguments[0].click();", filep);
		 
		/*
		 * WebElement uploadBtn =
		 * driver.findElement(By.xpath("//input[@id='file-upload']"));
		 * 
		 * uploadBtn.click();
		 */
        
        // Small wait to allow dialog to open
        Thread.sleep(2000);

        // 1️-- Copy file path to clipboard
        StringSelection filePath = new StringSelection("C:\\Users\\Omkar\\OneDrive\\Pictures\\aa.jpg");
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(filePath, null);

        // 2️-- Paste file path (CTRL + V)
        Robot robot = new Robot();
      //  robot.setAutoDelay(100);

        robot.keyPress(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_CONTROL);

        // 3️-- Press ENTER
        robot.keyPress(KeyEvent.VK_ENTER);
        robot.keyRelease(KeyEvent.VK_ENTER);
        
        Thread.sleep(3000);
        System.out.println("File Uploaded..");
        
        driver.findElement(By.xpath("//button[@type='submit']/span[text()='Start upload']")).click();
        Thread.sleep(2000);
        System.out.println("Click on Upload..");

        driver.quit();
    }
}
