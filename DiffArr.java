/*
3. Count All Pairs with Difference k
 Problem:
Find all pairs (i, j) such that |arr[i] - arr[j]| = k.
Example:
Input: arr = [1, 5, 3, 4, 2], k = 2  
Output: (1,3), (5,3), (3,1), (4,2)
*/
import java.util.*;
public class DiffArr
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		int a[] = new int[5];
		System.out.println("Enter The Values Of Array");
		for(int i = 0; i<a.length; i++)
		{
			a[i] = sc.nextInt();
		}
		
		System.out.println("Enter the Difference");
		int k = sc.nextInt();
		
		for(int i = 0; i<a.length; i++)
		{
			for(int j= 0; j<a.length; j++)
			{
				if (a[j] - a[i] == k || a[i] - a[j] ==k)
				{
					System.out.printf("pair found a[%d] - a[%d] = %d %d %d\n",i,j,k,a[i],a[j]);
					break;
				}
			}
			
		}
		
	}
}