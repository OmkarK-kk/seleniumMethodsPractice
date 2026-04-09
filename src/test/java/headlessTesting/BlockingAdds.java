package headlessTesting;

import java.io.File;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class BlockingAdds {

	public static void main(String[] args) {
		
		ChromeOptions option = new ChromeOptions();
		
		File file = new File("//C:\\Users\\Omkar\\OneDrive\\Desktop\\Automation Testing\\crx_file\\uBlock.crx");
		option.addExtensions(file);
		
		WebDriver driver = new ChromeDriver(option);
		driver.get("https://text-compare.com/");
		

	}

}
