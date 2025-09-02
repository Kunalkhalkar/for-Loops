//Q13. Write a java program to copy one array to another array.
import java.util.*;
public class cpyarr{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		int a[] = new int[5];
		System.out.println("Enter the values of array");
		for(int i=0; i<a.length; i++)
		{
			a[i] = sc.nextInt();
		}
		
		int ac[]= new int[a.length];
		for(int i=0,j=0; i<a.length; i++,j++)
		{
			ac[j] = a[i];
			
		}
		
		for(int i =0; i<ac.length; i++)
		{
		System.out.printf("copied array is : a-->[%d]--->%d \n", i,ac[i]);
		}
	}
}