package testnNG;

import org.testng.annotations.Test;
import org.testng.annotations.*;

public class BeforeAnnotation {
	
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
