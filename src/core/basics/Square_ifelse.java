package core.basics;

import java.util.Scanner;
public class Square_ifelse {
	
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter the Length of rectangle:");
		int length=sc.nextInt();
		
		System.out.print("Enter the Breadth rectangle:");
		int breadth=sc.nextInt();
		
		if(length==breadth) {
			System.out.print("It is a square.");
		}
		else {
			System.out.print("It is not a square.");
		}
		sc.close();
	}

}
