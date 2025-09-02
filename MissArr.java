/*Q12. Write a java program to find missing value in array.
Input : 1 4 6 7 11 15
Output : 2 3 5 8 9 10 12 13 14
*/
import java.util.*;
public class MissArr{
	public static void main(String x[]){
		Scanner sc = new Scanner(System.in);
		int a[] = new int[5],max=Integer.MIN_VALUE;
		
		System.out.println("Enter The Array Elements");
		for(int i= 0; i<a.length; i++){
		a[i] = sc.nextInt();
		}
		
		int min = a[0];
		
		for(int i= 0; i<a.length; i++)
		{
			if (a[i]>max){
				max = a[i];
			}
			
			if (a[i] < min){
				min = a[i];
			}
			
		}
		//bolean flag = false;
		int digit = min;
		for(int i = 0; i<=a.length; i++)
		{
			if(a[i] == digit)
			{
				digit++;
				i--;
			}
			else
			{
				System.out.println(digit);
				digit++;
			}
		}
		
}
}