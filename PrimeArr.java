//Q19. Write a java program to find prime number of a array.
import java.util.*;
public class PrimeArr{
	public static void main(String x[])
	{
		int a[] = new int [5];
		Scanner sc = new Scanner(System.in);
		boolean flag = true;
		for(int i=0; i<a.length; i++)
		{
			a[i] = sc.nextInt();
		}
		
		for(int i= 0; i<a.length; i++)
		{
			for(int j= 2; j<Math.sqrt(a[i]); j++)
			{
				if(a[i] % j==0)
				{
					flag = false;
				}			
			}
			if(flag)
			{
			System.out.println("prime values "+a[i]);
			}
			else
			{
				System.out.println("not prime values " +a[i]);
			}
		}
	}
}