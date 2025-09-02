//Q5. Write a java program to find positive and negative number in array.
import java.util.*;
public class PosNeg{
public static void main(String x[]){
	Scanner sc = new Scanner(System.in);
	int arr[] = new int[5];
	for(int i= 0; i < arr.length; i++){
		arr[i] = sc.nextInt();
		
	}
	for(int i=0; i<arr.length;i++){
		if(arr[i]<0){
			System.out.printf("a--->[%d]-->%d %s",i,arr[i]," is negative\n");
		}
		else {
			System.out.printf("a--->[%d]-->%d %s",i, arr[i],"is positive\n");
		}
	}
	
}
}