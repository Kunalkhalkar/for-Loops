/*
Q2. Write a java program to calculate sum of array is size 5.
*/
import java.util.*;
public class calculate{
	 //static int a[];
	public static void main(String x[]){
		int k=0;
		int a[] = new int[5];
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the values of array");
		for(int i=0; i<a.length;i++){
			a[i] =sc.nextInt();
			
		}
		for(int i=0; i<a.length;i++){
			
			k += a[i];
		}
		System.out.println("Addition is : "+k);
	}
}