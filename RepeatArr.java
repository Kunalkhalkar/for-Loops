/*
Q10. Write a program in java to find the maximum repeating number in a given array.
The array range is [0..n-1] and the elements are in the range [0..k-1] and k<=n..
 Expected Output:
 The given array is:
 2 3 3 5 3 4 1 7 7 7 7
 The maximum re peating number is: 7
*/
import java.util.*;
public class RepeatArr
{
	public static void main(String x[])
	{
		int a[] = new int[11], Ocount = 0, Ncount = 0 , max =a[0];
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the array elements");
		for(int i = 0; i<a.length; i++)
		{
			a[i] = sc.nextInt();
		}
		Arrays.sort(a);
		
		for(int i=0, j=1; j<a.length; i++,j++)
		{	
			//Ocount = 1;
			if (a[i] == a[j])
			{	
				Ocount++;
			}
			
			if(Ocount > Ncount)
			{
				Ncount = Ocount;
				max = a[i];
				Ocount = 1;
			}
		}
		if(max == 0)
		{
			System.out.println("no maximum occured number");
		}
		else
		{
			System.out.println(max);
		}
		
	}
}