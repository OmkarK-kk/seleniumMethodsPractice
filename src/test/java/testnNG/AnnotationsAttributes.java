package testnNG;

import org.testng.annotations.Test;

public class AnnotationsAttributes {
	
	//@Test(description = "This is After method" )
	//@Test(priority = 1)
	@Test(dependsOnMethods = {"Test1"})
	public void afterMethod()
	{
		System.out.println("After Method....");
	}
	
	//@Test(description = "This is Before method" )
	//@Test(timeOut =200)
	@Test(priority = 3)
	public void BeforeMethod() throws InterruptedException
	{
		Thread.sleep(400);
		System.out.println("Before method....");
	}

	//@Test(description = "This is Test1 method" ) 
	@Test(priority = 2)
	public void Test1()
	{
		System.out.println("This is test1....");
	}
	
	@Test(description = "This is Test2 method" )  //if priority is not set then the method executes first
	public void Test2()
	{
		System.out.println("This is test2....");
	}


}
