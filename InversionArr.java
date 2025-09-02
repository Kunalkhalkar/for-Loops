/*
Q8. Write a program in java to count the number of inversion in a given array
Expected Output :
 i<j && a[i] < a[j]
 The given array is : 1 9 6 4 5
 The inversions are: (9, 6) (9, 4) (9, 5) (6, 4) (6, 5)
 The number of inversion can be formed from the array is: 5
 //in simple words next value should be less than current
 */
 import java.util.*;
 public class InversionArr
 {
	 public static void main(String x[])
	 {
		 int a[] = new int[5];
		 int count = 0;
		 Scanner sc = new Scanner(System.in);
		 System.out.println("enter array element");
		 for(int i=0; i<a.length; i++)
		 {
			 a[i] = sc.nextInt();
		 }
		 for(int i=0; i<a.length; i++)
		 {
			 for(int j=i; j<a.length; j++)
			 {
				 if(a[i]>a[j])
				 {
					 System.out.printf("pair found a[%d] a[%d] %d %d\n",i, j, a[i],a[j]);
					 count++;
				 }
			
			 }
		 }System.out.println("Count of pairs :"+count);
	 }
 }