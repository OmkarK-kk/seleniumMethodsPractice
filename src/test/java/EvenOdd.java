
public class EvenOdd {
	
	public static void main(String[] args)
	{
		int[] a= {10,12,11,14,15};
		
		System.out.println("Even Numbers are......");
		for(int i=0; i<a.length; i++)
		{
			if(a[i]%2 == 0)
			{
				System.out.println(a[i]);
			}
		}
		System.out.println("Odd Numbers are......");
		for(int i=0; i<a.length; i++)
		{
			if(a[i]%2 != 0)
			{
				System.out.println(a[i]);
			}
		}
	}
	
	

}
