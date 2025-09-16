/*
Check Palindrome Using Two Pointers
Check if a array is a palindrome using the two-pointer approach.
*/
public class PalArr
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		int a[] = {1, 2, 3, 2, 1};
		
		for(int i =0,j= a.length-1; i<a.length/2; i++ , j--)
		{
			if (a[i] != a[j])
			{
				System.out.println("Array is not palindrome");
				break;
			}
			else
			{
				System.out.println("array is palindrome");
			}
		}
		
	}
}