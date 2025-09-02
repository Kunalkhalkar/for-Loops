/*
Q15. Write a java program to delete value at specific index of array.
Input : 1 2 3 4 5
Index : 2
Output : 1 2 4 5
*/
import java.util.*;
public class DelArr{
	public static void main(String x[]){
		Scanner sc = new Scanner(System.in);
		int a[] = new int[5];
		boolean flag = true;
		System.out.println("Enter the array elements");
		for(int i =0; i<a.length;i++){
			a[i] = sc.nextInt();
			
		}
		System.out.println("enter the index to delete");
		
		int del = sc.nextInt();
		int a2[] = new int[a.length-1];
		int j= a.length;
		
		if(del < a.length)
		{
		for(int i =0; i<a2.length; i++){
			if( i != del && flag){
				a2[i]=a[i];
				j++;
			
			}else{
				a2[i] = a[i+1];
				flag = false;
			}
		}
		for(int i=0; i<a2.length;i++)
		{
			System.out.println(a2[i]);
		}
		}else
		{
			System.out.println("array size is small");
		}
	}
}