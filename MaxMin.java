/*
Q3. Write a java program to find maximum and minimum number in array.
*/
import java.util.*;
public class MaxMin{
	public static void main(String x[]){
		Scanner sc =  new Scanner(System.in);
		int min = 0;
		int max = 0;
		int a[] = new int[5];
		for(int i=0; i<a.length;i++){
			a[i]= sc.nextInt();
			
		}
			max = a[0];
			min = a[0];
		for(int i=0; i<a.length; i++){
		
			
			if(a[i] > max){
				max = a[i];
			}
			
			if (a[i] < min){
				min = a[i];
			}
		}
			System.out.println("min "+min);
			System.out.println("max "+max);
		
	}
}