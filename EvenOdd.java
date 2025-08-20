/*
Q4. Write a java program to find even and odd number in array.
*/
import java.util.*;
public class EvenOdd{
	public static void main(String x[]){
		Scanner sc = new Scanner(System.in);
		int a[] = new int[5];
		
		System.out.println("enter the value of array");
		for(int i=0; i<a.length; i++){
			a[i] = sc.nextInt();
		}for(int i=0; i<a.length; i++){
			if(a[i] % 2 == 0){
				System.out.printf("a--->[%d], %s", a[i], "is even\n");
			}else {
				System.out.printf("a--->[%d], %s",a[i], "is odd\n");
			}
		}
	}
}