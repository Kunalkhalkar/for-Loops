/*
Maximum Sum Subarray of Size K
Find the maximum sum of a subarray with size k.
*/

import java.util.*;
public class SubArr
{
	public static void main(String x[])
	{
		int a[] = new int[5];
		int k = 3, sum =0, max =Integer.MIN_VALUE;
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the array element");
		
		for(int i=0; i<a.length; i++)
		{
			a[i] = sc.nextInt();
		}
		
		for(int i =0; i<=(a.length-k); i++)
		{
			sum = 0;
			
			for(int j = i; j<i+k; j++)
			{
				sum += a[j];
			}
			
			if(sum> max)
					max = sum;			
		}
		System.out.println(max);
		
	}
}