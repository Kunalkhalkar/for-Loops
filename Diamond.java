/*
      *                 
     * *                 
    * * *                 
   * * * *                  
  * * * * *                  
 * * * * * *
  * * * * *
   * * * *
    * * *
     * *
      *
*/
public class Diamond{
	public static void main(String x[]){
		boolean flag = true;
		for (int i =1; i<=6; i++){
			for(int j =1; j<=12; j++)
			{
				if (j>=8-i && j<=6+i && flag){
					System.out.print("*");
					flag = false;
				}else {
					System.out.print(" ");
					flag = true;
				}
			}System.out.println();
		}
	}
}