//Q8. Write a java program to calculate the sum of even or odd numbers.
import java.util.*;
public class EvenOdd2{
	public static void main(String x[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Array element");
		int a[] = new int[5],totalE=0,totalO=0;
		for(int i=0; i<a.length;i++){
			a[i]=sc.nextInt();
		}
		for(int i =0; i<a.length; i++){
			if(a[i] % 2 == 0){
				totalE= totalE + a[i];
				
				
			}else{
				totalO = a[i] + totalO;
			}
		}
		System.out.println("Even number addition is : "+totalE);
		System.out.println("odd addition is : "+totalO);
		
	}
}