package testnNG;

import org.testng.annotations.Test;

public class NewTest {
	
	@Test(enabled=true)
	public void NewTest1()
	{
		System.out.println("This is NewTest1..");
	}
	
	@Test(enabled=true)
	public void NewTest2()
	{
		System.out.println("This is NewTest2..");
	}
	
	@Test(enabled=false)
	public void NewTest3()
	{
		System.out.println("This is NewTest3..");
	}
	
	@Test(enabled=false)
	public void NewTest4()
	{
		System.out.println("This is NewTest4..");
	}

}
