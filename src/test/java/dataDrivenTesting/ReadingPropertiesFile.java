package dataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collection;
import java.util.Properties;
import java.util.Set;

public class ReadingPropertiesFile {

	public static void main(String[] args) throws IOException {
		
		//Location of properties file
		FileInputStream file = new FileInputStream(System.getProperty("user.dir")+"\\Testdata\\config.properties");
		
		//Loading properties file 
		Properties prObj = new Properties();
		prObj.load(file);
		
		//Reading data from properties file
		String url = prObj.getProperty("appUrl");
		String emailid= prObj.getProperty("email");
		String pwd = prObj.getProperty("password");
		String ordert= prObj.getProperty("order");
		String cust= prObj.getProperty("custid");
		
		System.out.println(url + " "+emailid +" "+ pwd +" "+ ordert +" "+ cust);
		
		//Reading all the keys from properties file
		Set<String> keys= prObj.stringPropertyNames();
		
		System.out.println(keys);
		
		Set<Object> key = prObj.keySet();
		System.out.println(key);
		
		//Reading all the values in properties file
		Collection<Object> values= prObj.values();
		System.out.println(values);
		
		file.close();

	}

}
