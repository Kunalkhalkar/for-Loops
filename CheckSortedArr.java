/*
4. Check If Array Is Sorted
 Problem:
Determine whether an array is sorted in non-decreasing order.
Example:
Input: [1, 2, 2, 3, 4]  
Output: true
*/
import java.util.*;
public class CheckSortedArr
{
	public static void main(String x[])
	{
		int a[] = new int[5];
		boolean flag = true;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Elements Of Array");
		
		for(int i = 0; i<a.length; i++)
		{
			a[i] = sc.nextInt();
		}
		
		for(int i=1; i<a.length; i++)
		{
			if(a[i] <= a[i-1])
			{
				flag = false;
				break;
			}
		}
		if(flag)
		{
			System.out.println("array is sorted");
		}
		else
		{
			System.out.println("array is not sorted");
		}
	}
}