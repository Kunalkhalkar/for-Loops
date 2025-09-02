//Q10.Write a java program to check array is palindrome or not.
//a[a.length-i-1] ----- 5 - i(0) - 1 =4 
//a[a.length-i-1] ----- 5 - i(1) - 1 =3
//a[a.length-i-1] ----- 5 - i(2) - 1 =2
import java.util.*;
public class ArrPal
{
	public static void main(String x[])
	{
		int a[] = new int[5];
		boolean flag = true;

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter array element");
		
		for(int i=0;i	<a.length; i++)
		{
			a[i] = sc.nextInt();
		}
		
		for(int i=0; i<a.length/2;i++){
			if(a[i] != a[a.length-i-1])
			{
				
				flag = false;
				break;
			}
			
		
			
		}
		if(flag)
		{
			System.out.println("array is palindrome");
		}else{
			System.out.println("array is not palindrome");
			
		}
}
}