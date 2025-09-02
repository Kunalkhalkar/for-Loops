/*
Sum of Two Numbers Equals Target
Given a sorted array and a target, check if there are two numbers that sum up to the target.

*/
import java.util.*;
public class SumArr
{
	public static void main(String x[])
	{
		 Scanner sc = new Scanner (System.in); //this is one approch
		int a[] = {10,20,30,40,50};//new int[5];
		
		System.out.println("enter the target value");
		int target = sc.nextInt();
		
		// for(int i=0,j=1; i<a.length;i++,j++)
		// {
			// if(a[i] + a[j] == target)
			// {
				// System.out.println("target found");
				// break;
			// }
			// else
			// {
				// System.out.println("not found");
			// }
		//}
		
		// for(int i= 0; i<a.length; i++)
		// {
			// a[i] = sc.nextInt();
		// }
			
		for(int i = 0; i<a.length; i++)
		{
			for(int j= 1; j<a.length; j++)
			{
				if(a[i] + a[j] == target)
				{
					
					System.out.printf("a[%d] + a[%d]\n", i,j);
					
				}
			}
		}
		
		
		
	}
}