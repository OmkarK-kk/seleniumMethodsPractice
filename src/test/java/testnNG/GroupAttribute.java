package testnNG;

import org.testng.annotations.Test;

public class GroupAttribute {
	
	@Test(groups = "Software company")
	public void Infosys()
	{
		System.out.println("This is software company 1");
	}
	
	@Test(groups = "Software company")
	public void TCS()
	{
		System.out.println("This is Software company 2");
	}
	
	@Test(groups = "Automobile company")
	public void Tata()
	{
		System.out.println("This is car 1");
	}
	
	@Test(groups = "Automobile company")
	public void Maruti()
	{
		System.out.println("This is car 2");
	}

}
