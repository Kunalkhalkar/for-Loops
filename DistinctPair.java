/*
Q9. Write a program in java to count all distinct pairs for a specific difference
Expected Output:
 The given array is:
 5 2 3 7 6 4 9 8
 The distinct pairs for difference 5 are: [7, 2] [8, 3] [9, 4]
 Number of distinct pairs for difference 5 are: 3
 */
 import java.util.*;
 public class DistinctPair
 {
	 public static void main(String x[])
	 {
		 int a[] = new int[8];
		 Scanner sc = new Scanner(System.in);
		 int count = 0;
		 System.out.println("Enter the array elements");
		 
		 for(int i = 0; i<a.length; i++)
		 {
			 a[i] = sc.nextInt();
		 }
		 
		 System.out.println("Enter The Difference");
		 int d = sc.nextInt();
		 
		 for(int i=0; i<a.length; i++)
		 {
			 for(int j= 0; j<a.length; j++)
			 {
				 if(a[i] - a[j] == d)
				 {
					 System.out.printf("pair for a[%d] --> a[%d] %d %d\n", i, j, a[i], a[j] );
					 count++;
				 }
			 }
		 }
		 System.out.println("pairs are : " +count);
	 }
 }