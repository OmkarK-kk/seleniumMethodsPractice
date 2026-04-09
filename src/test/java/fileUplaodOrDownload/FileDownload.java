package fileUplaodOrDownload;

import java.util.HashMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class FileDownload {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriverManager.chromedriver().setup();
		
		ChromeOptions option = new ChromeOptions();
		
		HashMap<String, Object> hm = new HashMap<String, Object>();
		hm.put("download.default.directory", "C:\\Users\\Omkar\\OneDrive\\Documents\\MyDocs");
		hm.put("download.prompt_for_download", false);
		hm.put("plugins.plugins_disabled", new String[] {"Chrome PDF Viewer"});
		
		option.setExperimentalOption("prefs", hm);
		
		WebDriver driver = new ChromeDriver(option);
		
	//	driver.get("https://file-examples.com/index.php/sample-documents-download/sample-pdf-download/");
		driver.get("https://filesamples.com/formats/pdf");
	//	Thread.sleep(2000);
		driver.findElement(By.xpath("/html/body/div[1]/main/div[3]/div[1]/div/div[1]/a/span")).click();

	}

}
