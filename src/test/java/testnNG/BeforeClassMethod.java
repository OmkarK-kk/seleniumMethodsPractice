package testnNG;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class BeforeClassMethod {
	
	@BeforeClass
	public void BeforeClassMethod()
	{
		System.out.println("Before class method....");
	}
	
	@AfterMethod
	public void afterMethod()
	{
		System.out.println("After Method....");
	}
	
	@BeforeMethod	
	public void BeforeMethod()
	{
		System.out.println("Before method....");
	}
	
	@Test
	public void Test1()
	{
		System.out.println("This is test1....");
	}
	
	@Test
	public void Test2()
	{
		System.out.println("This is test2....");
	}


}
