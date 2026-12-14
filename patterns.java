package mandip;

import java.util.Scanner;

public class patterns {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("enter the no of iteration : ");
		int n=sc.nextInt();
		
			for(int i=n;i>=1;i--) {
			for(int k=0;k<(n-i);k++){
				
				System.out.print(" ");
			}
			
			for(int j=((i*2)-1);j>=1;j--) {

				System.out.print("*");
	
				
			}
			System.out.println();
		}
		// TODO Auto-generated method stub
sc.close();
	}

}
