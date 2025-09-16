/*
2. Check for Triplets with Zero Sum
Problem:
Check if any three elements in the array sum to 0.
Example:
Input: [-1, 0, 1, 2, -1, -4]  
Output: (-1, 0, 1), (-1, -1, 2)
		[-4,-1,-1,0,1,2]
*/
import java.util.*;
public class Triplets
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		int a[] = {-1, 0, 1, 2, -1, -4};//new int[5];
		/*
		for(int i=0; i<a.length; i++)
		{
			a[i]= sc.nextInt();
		}
		*/
		Arrays.sort(a);
		for(int i = 0; i<a.length; i++)
		{
			System.out.println(a[i]);
		}
		
		for(int i = 0; i<a.length; i++)
		{
			
		}
		
	}
}