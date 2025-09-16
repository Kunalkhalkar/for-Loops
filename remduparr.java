/*
Q18. Write a java program to remove duplicates values of array.
[10, 20, 10, 40, 40]

*/
import java.util.*;
public class remduparr{
	public static void main(String x[])
	{	Scanner sc = new Scanner(System.in);
		System.out.println("Enter the element of array");
		int a[] = new int[5];
		int i =0;
		for(i=0; i<a.length; i++)
		{
			a[i] = sc.nextInt();
		}
		boolean flag = true; 
		int ac[] = new int[a.length]
		for(i=0; i<a.length; i++)
		{ flag= true;
			for(int j=i; j<a.length; j++)
			{
				if(a[i] == a[j] && flag)
				{
					System.out.println(a[i]);
					flag = false;
				}
			}
		}
	}
	
}