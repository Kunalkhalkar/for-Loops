	/*
	Q6. Write a java program to search element in array , its element found or not.*/
	import java.util.*;
	public class SearchArr{
		public static void main(String x[]){
			Scanner sc = new Scanner(System.in);
			int arr[] = new int[5];
			System.out.println("enter the element of array");
			for(int i= 0; i<arr.length; i++){
				arr[i]= sc.nextInt();
			}
			System.out.println("enter the target element");
			int target = sc.nextInt();
		
			for(int i=0; i<arr.length;i++){ 
			if (arr[i] == target){
				System.out.printf("arr--->[%d],%s",i,"item found on this index of array\n");
				break;
			}else {
				System.out.println(target + " Item not found");
			}
			}
	}
	}