/*
Q1. Write a java program to take input from array of size 5 and display it.
*/
import java.util.*;
public class DisArr{
	static int a[];
	public static void main(String x[]){
		Scanner sc = new Scanner(System.in);
		a= new int[5];
		System.out.println("Enter Array Value");
		for (int i = 0; i <a.length;i++ ){
			a[i]=sc.nextInt();
			
		}
		
		//display the array element
		System.out.println("-----------------------------------");
		for(int i =0; i<a.length; i++){
			System.out.printf("a[i]"a[i]);
			
		}
	}
}