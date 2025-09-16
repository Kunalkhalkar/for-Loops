/*
Move Zeros to End
Move all 0's to the end of the array while maintaining the order of non-zero elements.
*/
import java.util.*;
public class OrderArr
{
	public static void main(String x[])
	{
		int a[] = {10,20,30,0,0,20};//new int[5];
		Scanner sc = new Scanner(System.in);	
		int b[] = new int[a.length];
		
		//Arrays.sort(a);
		
		for(int i=0, j=0; i<a.length; i++)
		{
			if(a[i] != 0)
			{
				b[j] = a[i];
				j++;	
			}
		}
		
		for(int i =0; i<b.length; i++)
		{
			System.out.println(b[i]);
		}
		
	}
}