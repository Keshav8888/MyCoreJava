package core.basics;

import java.util.Scanner;

public class Marriage_ifelse {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter your age:");
		int age=sc.nextInt();
		
		if(age>=18) {
			System.out.print("You are eligible for marriage.");
		}
		else {
			System.out.print("You are not eligible for marriage.");
		}
		sc.close();
	}
}
