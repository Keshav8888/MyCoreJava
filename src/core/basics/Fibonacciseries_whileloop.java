package core.basics;

import java.util.Scanner;

public class Fibonacciseries_whileloop {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter the Range:");
		int n=sc.nextInt();
		
		int a=0,b=1,c=0;
		int i=1;
		while(i<=n) {
			System.out.print(a+" ");
			c=a+b;
			a=b;
			b=c;
			i++;
		}
		sc.close();
	}
}
