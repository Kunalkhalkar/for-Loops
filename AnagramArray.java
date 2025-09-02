/*
Check if Two arrays Are Anagrams (Using Sorting and Two Pointers)
Check if two arrays are anagrams using sorting and comparing via two pointers.
*/
import java.util.*;
public class AnagramArray
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		int a[] = new int[5];
		int b[] = new int[5];
		boolean flag = true;
		
		System.out.println("Enter the element of first Array");
		
		for(int i = 0; i<a.length; i++)
		{ 
			a[i] = sc.nextInt();
		}
		Arrays.sort(a);
		System.out.println("Enter the element of seecond Array");
		for(int i =0; i<b.length; i++)
		{
			b[i] = sc.nextInt();
		}
		Arrays.sort(b);
		
		for(int i = 0,j= 0; i<a.length; i++, j++)
		{
				if(a[i] != b[j])
				{
					flag = false;
					break;
					
				}
			
		}
		if(flag)
		{
			System.out.println("The array is Anagram");
		}
		else
		{
			System.out.println("The array is not Anagram");
		}
	
	}
}