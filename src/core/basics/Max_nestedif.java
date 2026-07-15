package core.basics;

import java.util.Scanner;

public class Max_nestedif {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter the 1st number:");
		int a=sc.nextInt();
		
		System.out.print("Enter the 2nd number:");
		int b=sc.nextInt();
		
		System.out.print("Enter the 2nd number:");
		int c=sc.nextInt();
		
		if(a>b) {
			if(a>c) {
				System.out.print("A is max.");
			}
			else {
				System.out.print("C is max.");
			}
		}
		else if(b>c) {
			System.out.print("B is max.");
		}
		else {
			System.out.print("C is max.");
		}
		
		
		
		sc.close();
	}
}
