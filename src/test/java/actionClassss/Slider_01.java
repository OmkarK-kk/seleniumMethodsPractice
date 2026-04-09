package actionClassss;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Slider_01 {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://jqueryui.com/slider/");
		
		driver.switchTo().frame(0);
		WebElement slider = driver.findElement(By.xpath("//span[@tabindex='0']"));
		
		Actions act = new Actions(driver);
		
		System.out.println("default location :" +slider.getLocation());
		act.dragAndDropBy(slider, 50, 70).perform();
		System.out.println("After Action : "+slider.getLocation());
		
		System.out.println(slider.getLocation().getX());  //x loc 
		System.out.println(slider.getLocation().getY());  //y loc

	}

}
