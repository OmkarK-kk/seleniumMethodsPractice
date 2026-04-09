package dropDownHandling;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class List_Dropdown {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
		WebElement drop = driver.findElement(By.xpath("//select[@id='country']"));
		Select drp = new Select(drop);
		
		List<WebElement> dropdown = drp.getOptions();
		System.out.println("Total Dropdowns : "+dropdown.size());
		
		  for(int i=0; i<dropdown.size(); i++) 
		  {
			  dropdown.get(i).click();
			  System.out.println(dropdown.get(i).getText()); 
		  }
		  
		  for(int i=0; i<dropdown.size(); i++)
		  {
			  if(dropdown.get(i).getText().equalsIgnoreCase("Rasikajhjjh"))
			  {
				  dropdown.get(i).click();
				  System.out.println("Selected option : "+dropdown.get(i).getText());
				  break;
			  }
		  }
		  
		  //Trim spaces
		  for(int i = 0; i<dropdown.size(); i++) 
		  {
			    String optionText = dropdown.get(i).getText().trim();
			    
			    if(optionText.equalsIgnoreCase("Rasikajhjjh")) 
			    {
			        dropdown.get(i).click();
			        System.out.println("Selected option : " +optionText);
			        break;
			    }
		  }
		  
			/*for particular value
			 * 
			 * for(WebElement drpd : dropdown) 
			 * { 
			 * 	if(drpd.getText().equalsIgnoreCase("hghg"))
			 * 		{ 
			 * 			drpd.click(); 
			 * 			System.out.println("Selected option : "+drpd.getText());
			 * 			break; 
			 * 		} 
			 * }
			 */
		
		/*
		 * for(WebElement dr : dropdown) 
		 * {
		 * if(dr.getText().equalsIgnoreCase("ghgh"))
		 * 	{
		 * 	 	dr.click(); 
		 * 		System.out.println(dr.getText());
		 * 		break;
		 * 	} 	
		 * }
		 */

	}

}
