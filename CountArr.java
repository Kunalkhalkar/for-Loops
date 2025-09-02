/*
6. Count Number of Even and Odd Elements
 Problem:
Count how many even and odd elements are present.
Example:
Input: [1, 2, 3, 4, 5, 6]  
Output: Even: 3, Odd: 3
*/
import java.util.*;
public class CountArr
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		int a[] = new int[6],countE = 0, countO= 0; 
		System.out.println("Enter the element of array");
		
		for(int i =0; i<a.length; i++)
		{
			a[i] = sc.nextInt();
		}
		
		for(int i=0; i<a.length; i++)
		{
			if((a[i] % 2) == 0)
			{
				countE++;
			}
			else
			{
				countO++;
			}
		}
		System.out.printf("Even number count is %d and Odd number count is %d",countE , countO);
	}
	
}