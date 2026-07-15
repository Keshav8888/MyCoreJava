package core.basics;

import java.util.Scanner;

public class Fibonacciseries_forloop {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter the Range:");
		int n=sc.nextInt();
		
		int a=0,b=1,c=0;
		for(int i=1;i<=n;i++) {
			System.out.print(a+" ");
			c=a+b;
			a=b;
			b=c;
			
		}
		
		sc.close();
	}
}
