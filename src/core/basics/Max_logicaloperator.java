package core.basics;

import java.util.Scanner;

public class Max_logicaloperator {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter the 1st number:");
		int a=sc.nextInt();
		
		System.out.print("Enter the 2nd number:");
		int b=sc.nextInt();
		
		System.out.print("Enter the 3rd number:");
		int c=sc.nextInt();
		
		if(a>b && a>c) {
			System.out.print("A is maximum.");
		}
		else if(b>a && b>c) {
			System.out.print("B is maximum.");
		}
		else {
			System.out.print("C is maximum.");
		}
		
		
		sc.close();
	}
}
