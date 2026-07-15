package core.basics;

import java.util.Scanner;

public class Max_TernaryOperator {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter the 1st num:");
		int a = sc.nextInt();
		
		System.out.print("Enter the 2nd num:");
		int b = sc.nextInt();
		
		int max = (a>b) ? a:b;
		System.out.print("Max number is: "+max);
		
		sc.close();
	}
}
