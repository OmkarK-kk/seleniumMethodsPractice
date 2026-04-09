package fileUplaodOrDownload;

import java.io.File;
import java.time.Duration;
import java.util.HashMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class FileDownload1 {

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
		
		FileDownload1 obj = new FileDownload1();
        boolean status = obj.isFileDownloaded(dllocation, filename, 30);

        if (status) {
            System.out.println("File downloaded successfully");
        } else {
            System.out.println("File NOT downloaded");
        }

        driver.quit();
}
	
	public boolean isFileDownloaded(String dllocation, String filename, int timeout) throws InterruptedException {

	    File dir = new File(dllocation);
	    File[] files = dir.listFiles();
	    
        int count = 0;

        while (count < timeout) {

	    if (files != null) {
	        for (File file : files) {
	            if (file.getName().equals(filename) && !file.getName().contains(".crdownload")) 
	            {
	                return true;
	            }
	        	}
	    	}
	    	Thread.sleep(1000); // wait 1 second
	    	count++;
        	}
	    return false;
	}
}
