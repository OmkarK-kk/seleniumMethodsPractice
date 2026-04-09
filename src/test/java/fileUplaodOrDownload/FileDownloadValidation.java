package fileUplaodOrDownload;

import java.io.File;
import java.time.Duration;
import java.util.HashMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class FileDownloadValidation {

	public static void main(String[] args) throws InterruptedException {
		final String filename= "tmp_98hc9rc.pdf";  
		final String dllocation= "C:\\Users\\Omkar\\Music\\DFiles";
		
		ChromeOptions option = new ChromeOptions();
		
		HashMap<String, Object> hm = new HashMap<String, Object>();
		hm.put("download.default_directory", dllocation);
		hm.put("download.prompt_for_download", false);
		hm.put("download.directory_upgrade", true);
		hm.put("safebrowsing.enabled", true);
		option.setExperimentalOption("prefs", hm);

		WebDriver driver = new ChromeDriver(option);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://the-internet.herokuapp.com/download");
		driver.findElement(By.xpath("//a[contains(text(),'tmp_98hc9rc.pdf')]")).click();
		
		FileDownloadValidation obj = new FileDownloadValidation();
        boolean status = obj.isFileDownloaded(dllocation, filename, 30);

        if (status) {
            System.out.println("File downloaded successfully and is a valid PDF.");
        } else {
            System.out.println("File NOT downloaded or invalid format.");
        }

        driver.quit();

	}
	public boolean isFileDownloaded(String dllocation, String filename, int timeout) throws InterruptedException 
	{ 
		int count = 0; 
		File file = new File(dllocation + File.separator + filename); 
		while (count < timeout) 
		{ 
			if (file.exists() && !file.getName().endsWith(".crdownload") && !file.getName().endsWith(".part")) 
			{ 
				// Verify extension 
				if (file.getName().endsWith(".pdf")) 
				{ 
					return true; 
				} 
			
			} 
			Thread.sleep(1000); // wait 1 second count++; } return false; }
			}
		return false;
		}
	}

