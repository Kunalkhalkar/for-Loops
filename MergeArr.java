/*
Merge Two Sorted Arrays (No Extra Space)
Merge two sorted arrays in-place using the two-pointer method.
*/
import java.util.*;
public class MergeArr
{
	public static void main(String x[])
	{
		int a[] = {10,20,30,40,50};
		int b[] = {60,70,80,90,100};
		int c[] = new int[a.length + b.length];
		
		for(int i=0,j=a.length, i<a.length; i++,j++)
		{
			c[i] = a[i];
			c[j] = b[i];			
		}
		for(int i=0; i<c.length; i++)
		{
			System.out.println(c[i]);
		}
	}
}