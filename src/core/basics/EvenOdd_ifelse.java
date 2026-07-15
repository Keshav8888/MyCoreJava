package core.basics;

import java.util.Scanner;

public class EvenOdd_ifelse {

	public static void main(String args[]) {
		Scanner sc= new Scanner(System.in);
		
		System.out.print("Enter a number:");
		int n=sc.nextInt();
		
		if(n%2 == 0) {
			System.out.print("The number is Even.");
		}
		else {
			System.out.print("The number is Odd.");
		}
		
		sc.close();
	}
	
}
