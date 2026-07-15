package core.basics;

import java.util.Scanner;

public class PosNeg_ladderif {

	public static void main(String args[]) {
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter the number:");
		int n=sc.nextInt();
		
		if(n>0) {
			System.out.print("The number is positive.");
		}
		else if(n==0) {
			System.out.print("The number is neither positive nor negative.");
		}
		else {
			System.out.print("The number is negative.");
		}
		sc.close();
	}
	
}
