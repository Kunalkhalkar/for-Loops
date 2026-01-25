/*
         *
		* *
	   *   *
	  *     *
	 * * * * *
	 
*/
public class HollowP{
	public static void main(String x[]){
		boolean flag = true;
		for(int i=1; i<=5; i++){
			for(int j=1; j<=10; j++){
				if(j==6-i || j==4+i || i== 5 && flag ){
					System.out.print("*");
					flag = false;
				}else{
					System.out.print(" ");
					flag = true;
					
				}
			}System.out.println();
		}		
	}
}