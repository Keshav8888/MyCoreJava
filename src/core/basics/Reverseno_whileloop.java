package core.basics;

import java.util.Scanner;

public class Reverseno_whileloop {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter the number:");
		int a=sc.nextInt();
		
		int b=0;
		while(a>0) {
			 b=b*10+a%10;
			a=a/10;
		}
		System.out.print("Reversed number is:"+b);
		
		sc.close();
	}
}
