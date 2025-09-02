/*
Find Intersection of Two Sorted Arrays
Return the intersection of two sorted arrays using two pointers.
*/
import java.util.*;
public class InterSectionArray
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		int a[] = new int[5];
		int b[] = new int[5];
		
		
		System.out.println("Enter the first Array Element");
		for(int i=0; i<a.length; i++)
		{
			a[i] = sc.nextInt();
		}
		
		System.out.println("Enter the Second Array Element");
		for(int i=0; i<a.length; i++)
		{
			b[i] = sc.nextInt();
		}
		
		Arrays.sort(a);
		Arrays.sort(b);
		
		for(int i=0,j=1; i<a.length; i++,j++)
		{
			
			if(a[i] == b[j-1])
			{
				System.out.printf("intersection found a[%d]---->b[%d],%d %d\n",i , (j-1),a[i],b[j-1]);
				
			}
		
		}
		
 		
	}
}
