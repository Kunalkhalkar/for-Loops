//Q21. Write a java program to find duck number of a array.
import java.util.*;
public class DuckArr{
	public static void main(String x[])
	{
		int a[] = new int[5], temp=0;
		Scanner sc = new Scanner(System.in);
		boolean flag = false;
		System.out.println("Enter The Array Element");
		for(int i=0; i<a.length; i++)
		{
			a[i] = sc.nextInt();
		}
		for(int i= 0; i<a.length; i++)
		{
				temp = a[i];
				for(;a[i] != 0;)
				{
					if(a[i] %10 ==0)
				{
					flag = true;
					break;
				}else
				{
					a[i] /=10;
					
				}
				}
				a[i]=temp;
				if(flag)
				{
					System.out.printf("number is duck a[%d] %d\n", i, a[i]);
				}
				
				
				
			
		}
	}
}