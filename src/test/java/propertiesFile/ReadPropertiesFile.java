package propertiesFile;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

public class ReadPropertiesFile {
	
	Properties properties;
	String path = "C:\\Users\\Omkar\\eclipse-workspace\\Selenium_practice\\src\\test\\java\\propertiesFile\\config.properties";
	
	public void ReadConfigFile() throws IOException
	{
		properties = new Properties();
		FileInputStream fis = new FileInputStream(path);
		properties.load(fis);
	}
	
	public String getURL()
	{
		String url = properties.getProperty("URL");
		return url;
	}
	
	public String getUsername()
	{
		String username = properties.getProperty("username");
		return username;
	}
	
	public String getPassword()
	{
		String password = properties.getProperty("password");
		return password;
	}
	
	
}
