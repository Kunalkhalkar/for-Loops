/*
Q14. Write a java program to insert value at specific index of array.
Input : 1 2 3 4 5
Index : 2
Value : 200
Output : 1 2 200 3 4 5
*/
import java.util.*;
public class InsertArr{
public static void main(String x[]){
	Scanner sc = new Scanner(System.in);
	// System.out.println("enter the size of array");
	// int s = sc.nextInt();
	int a[] = new int[5]; //int[s];
	
	System.out.println("enter the values of array");
	for(int i=0; i<(a.length-1);i++){
		a[i] = sc.nextInt();
	}
	
	System.out.println("enter the index number");
	int index = sc.nextInt();
	
	System.out.println("enter the value");
	int value = sc.nextInt(); 	
	
	for(int i=(a.length-2); i>=index;i--)
		{
		  a[i+1]=a[i];
		}
		a[index]=value;
		System.out.println("Display array after inserting");
		for(int i=0; i<a.length; i++)
			{ System.out.printf("a[%d]---->%d\n",i,a[i]);
		}
	}
}