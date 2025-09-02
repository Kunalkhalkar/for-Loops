//Q9. Write java program to merge two array and display it.
import java.util.*;
public class ArrAdd
{
	public static void main(String x[])
	{	
		int a[] = new int[5];
		int b[] = new int[5];
		int c[] = new int[a.length + b.length];
		int k = 0;
		Scanner xyz = new Scanner(System.in);
		System.out.println("Eneter first array elements");
		 for(int i=0;i<a.length;i++)	
		{
			 a[i] = xyz.nextInt();
		 }
		 System.out.println("Enter second array elements");
		 for(int i=0; i < b.length; i++)
		{
			b[i] =xyz.nextInt();
	}
		
		
		for(int i=0; i < a.length; i++)
		{
			c[k]=a[i];
			k++;
		}
		for(int i=0; i < b.length; i++)
		{
			c[k] = b[i];
			k++;
		}
		for(int i =0; i < c.length; i++){
		System.out.println("merge array of :"+ c[i]);
		}
		
	}
}

	
	

			
			
		
		
	
