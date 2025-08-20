/*
WAP TO Sort An Array
*/
import java.util.*;
public class SortArray{
	public static void main(String x[]){
	Scanner sc = new Scanner(System.in);
	int min =0 ,max,temp= 0, count =0;
	int a[] = new int[]{55,40,44,66,45};
	//System.out.println("Enter the array element");
	
	for (int i = 0; i < a.length; i++){
			
			for(int j = 0; j < (a.length - 1); j++){
		
			if (a[j] > a[j+1]){
				
				temp = a[j];
				a[j] = a[j+1];
				a[j+1] = temp;
				
				
			}
			}
			
		}
		for(int i=0; i<a.length; i++){
			System.out.println(a[i]);
			
		}
		
		}
		
	}
	
