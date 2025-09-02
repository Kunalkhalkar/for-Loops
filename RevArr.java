//Q7. Write a java program to display the reverse array.
import java.util.*;
public class RevArr{
	public static void main(String x[]){
		int arr[] = new int[6],temp;
		Scanner sc = new Scanner(System.in);
		System.out.println("enter array element");
		
		for(int i= 0; i<arr.length; i++){
			arr[i]= sc.nextInt();
		}
		
		// for (int i = arr.length-1; i>=0; i--){
			// System.out.printf("%d,%s",arr[i],"\t");
		// }
		//--------------------------------------------------------
		for(int i=0,j=arr.length-1; i<arr.length/2; i++,j--)
		{
			temp = arr[i];
			arr[i] = arr[j];
			arr[j] = temp;
			
		}
		for(int i= 0; i<arr.length; i++)
		{
			System.out.println(arr[i]);
		}
	}
}