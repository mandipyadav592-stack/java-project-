package mandip;

import java.util.Scanner;

public class table {

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter  no  1 of table");
	int n=sc.nextInt();
	System.out.println("enter no 2 of table");
	int a=sc.nextInt();
	for(int i=1;i<=10;i++) {
		for(int j=n;j<=a;j++) {
			System.out.print(j + "*" + i + "="+ j*i + "\t");
		}
		System.out.println();
	}
sc.close();
	}

}
