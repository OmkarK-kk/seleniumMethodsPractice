package testnNG;

import org.testng.annotations.Test;

public class SimpleTest {
	
	@Test(invocationCount = 5)
	public void Test1()
	{
		System.out.println("This is test1....");
	}
	
	@Test(invocationCount = 2)
	public void Test2()
	{
		System.out.println("This is test2....");
	}

}
