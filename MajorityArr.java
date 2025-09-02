/*
Q17.  Write a java program to check majority element of array.
{another logic not accurate}
*/
import java.util.*;
public class MajorityArr
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		int a[] = new int[5],ac[] = new int[a.length];
		int count = 0;
		System.out.println("Enter array elements");
		
		for(int i=0; i<a.length; i++)
		{
			a[i] = sc.nextInt();
		}
		
		for(int i=0; i<a.length; i++)
		{	count = 0;
			for(int j=i; j<a.length; j++)
			{
				if (a[i]==a[j])
				{
					count++;
				}
				
			}
			
			ac[i]=count;
			System.out.println("count of a ["+i+"] is : " + count);
			System.out.println(ac[i]);
		}
		int max = Integer.MIN_VALUE;
		for(int i= 0; i<ac.length; i++){
			if(ac[i] > max)
			{
				max= ac[i];
			}
		}
		System.out.println(	max);
	}
	
}