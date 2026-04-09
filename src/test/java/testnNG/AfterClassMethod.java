package testnNG;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.*;
import org.testng.annotations.Test;

public class AfterClassMethod {
	
	@BeforeSuite
	public void BeforeSuite()
	{
		System.out.println("Before suite....");
	}
	
	@AfterSuite
	public void AfterSuite()
	{
		System.out.println("After Suite....");
	}
	
	@BeforeTest
	public void BeforeTest()
	{
		System.out.println("Before test ....");
	}
	
	@AfterTest
	public void AfterTest()
	{
		System.out.println("After test ....");
	}
	
	@BeforeClass
	public void BeforeClassMethod()
	{
		System.out.println("Before class method....");
	}
	
	@AfterClass
	public void AfterClassMethod()
	{
		System.out.println("After class method....");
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
