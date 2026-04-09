package testnNG;

import org.testng.annotations.*;

public class AfterMethodAnnotation {
	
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
