/*
Q11. Print array elements at even indices.
Input: arr = [4, 9, 7, 11, 6]
Output: 4 7 6
Explanation: Even indices → 0, 2, 4 → elements 4, 7, 6.

*/
import java.util.*;
public class EvenArr{
	public static void main(String x[]){
		int arr[] = new int[5];
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the element of array");
		
		for(int i =0; i<arr.length; i++){
			arr[i] = sc.nextInt();
		}
		
		for(int i= 0; i<arr.length; i++){
			if ( i == 0 || i % 2 ==0 ){
				System.out.printf("arr-->[%d]--> %d\t",i, arr[i]);
			}
		}
	}
}