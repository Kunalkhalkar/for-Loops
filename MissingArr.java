/*
5. Find Missing Number in 1 to N
Problem:
Find a missing number from 1 to N in array of N-1 size.
Example:
Input: [1, 2, 4, 5], N = 5  
Output: 3
*/
import java.util.*;
public class MissingArr
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		boolean flag = true;
		int a[] = {1, 4, 2, 3, 6};//new int[5];
		System.out.println("Enter The Array Element");
		
		for(int i=0; i>a.length; i++)
		{
			a[i] = sc.nextInt();
		}
		Arrays.sort(a);
		//[0, 1, 2, 3, 5]  //4 is missing
		
		for(int i=0; i<a.length; i++)
		{
			//for(int j = 0; j<a.length; j++)
			//{
				if(a[i] == (i+1))
				{
					flag = false;
					//break;
				}else
				{
					flag = true;
					
				}
				if(flag)
				{
					System.out.println((i+1));
				}
				
			//}	
		}
		
	}
}