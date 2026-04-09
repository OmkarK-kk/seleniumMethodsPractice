package fileUpload;

import java.io.File;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;

public class FileDownload {

    public static void main(String[] args) {

        // 1. Download folder
        String downloadPath = System.getProperty("user.dir") + "\\Selenium_practice\\downloads";

        // 2. Chrome preferences
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("download.default_directory", downloadPath);
        prefs.put("download.prompt_for_download", false);
        prefs.put("safebrowsing.enabled", true);

        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("prefs", prefs);

        // 3. Launch browser
        WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // 4. Open page & download
       // driver.get("https://filesamples.com/formats/bmp");
        driver.get("https://chromedriver.storage.googleapis.com/index.html?path=2.0/");
        
        driver.findElement(By.xpath("//a[contains(text(),'chromedriver_win32.zip')]")).click();
        
     // 6. Validate downloaded file
        File downloadedFile = new File(downloadPath + "\\chromedriver_win32.zip");

        Assert.assertTrue(downloadedFile.exists(),"Downloaded file not found in local folder");

        driver.quit();
    }
}
