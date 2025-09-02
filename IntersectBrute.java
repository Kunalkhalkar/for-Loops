/*
7. Find Intersection of Two Arrays
 Problem:
Print common elements in two arrays using brute force.
Example:
Input: arr1 = [1, 2, 3], arr2 = [2, 3, 4]  
Output: 2, 3

*/
import java.util.*;
public class IntersectBrute
{
	public static void main(String x[])
	{
		int a[] = new int[5];
		int b[] = new int[5];
		int k;
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the First array");
		for(int i =0; i<a.length; i++)
		{
			a[i] = sc.nextInt();
		}
		
		System.out.println("Enter the Second array");
		
		for(int i= 0; i<b.length; i++)
		{
			b[i] = sc.nextInt();
		}
		
		for(int i=0; i<a.length; i++)
		{
			for(int j=0; j<b.length; j++)
			{
				if(a[i] == b[j])
				{
					System.out.printf("intersection found a[%d]---->b[%d]---->%d\n", i, j, a[i]);
				}
			}
		}
		
	}
}