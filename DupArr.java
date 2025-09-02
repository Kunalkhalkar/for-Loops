/*
Remove Duplicates from Sorted Array
Remove duplicates from a sorted array using two pointers and return new length.
*/
public class DupArr
{
	public static void main(String x[])
	{
		int count = 1;
		int a[] = {10,20,30,30,30,40,40};//new int[5];
		for(int i=0, j= 1; j<a.length; i++, j++)
		{	//count = 1;
			if(a[i] == a[j]){
				count++;
			}
			else
			{
				if(count>=1)
				{
					System.out.println(a[i]);
					a[i]
				}
				count = 1;
			}
		}
	}
}