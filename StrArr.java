//Q22. Write a java program to find strong number of a array.
// Example : A strong number is one in which the factorial of the digits
// equals the number itself. 1, 2, 145.

import java.util.*;
public class StrArr{
	public static void main(String x[])
	{
	int a[] = new int [5];
	int digit;
		Scanner sc = new Scanner(System.in);
		int temp = 0, fact=0,finfact= 0;
		boolean flag = false;
		System.out.println("Enter The Array Elements");	
		for(int i = 0; i<a.length; i++)
		{
			a[i]= sc.nextInt();
		}
		for(int i=0; i<a.length; i++)
		{	
		
		temp = a[i];
		finfact =0;
		for(;a[i]!=0;)
			{
				flag = false;
				digit = 0;
				digit = a[i] % 10;
				
				if (digit !=0 && a[i] !=0)
				{fact = 1;
					
					for(int j = 1; j<=digit; j++)
					{
						fact = fact * j;
					}
					finfact = finfact + fact;						
				}
				a[i] /= 10;
			}	
			a[i]= temp;	
			if(finfact == a[i])
					{
						flag = true;
					}
			if(flag)
			{
				System.out.printf("a[%d] number is Strong %d \n",i,a[i]);
			}
			else
			{
				System.out.printf("a[%d] number is not Strong %d \n",i,a[i]);
			}
			
		}
	}
}