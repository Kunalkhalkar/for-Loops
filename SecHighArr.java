/*
Q16. Write a java program to find second highest value of array.
Input : 10 30 50 20 40
Output : 40

*/
import java.util.*;
public class SecHighArr
{
	public static void main(String x[]){
		Scanner sc = new Scanner(System.in);
		
		int a[] = new int[5];
		System.out.println("Enter the array element");
		
		for(int i =0; i<a.length; i++)
		{
			a[i]= sc.nextInt();
		}
		
		int max=a[0],SecMax = Integer.MIN_VALUE;
		for(int i = 0; i<a.length; i++)
		{
			if (a[i] > max)
			{
				SecMax = max;
				max = a[i];
			}
			else if(a[i]>SecMax && a[i]!=max)
		   { 
			SecMax=a[i];
		   }
		   else{
		   }

			
		}
		if(SecMax!=Integer.MIN_VALUE)
		{
			System.out.println("Second maximum value is : "+ SecMax);
		}
		else
		{
			System.out.println("there is no second maximum");
		}
	}
}