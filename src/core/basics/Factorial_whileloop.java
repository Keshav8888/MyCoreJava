package core.basics;

import java.util.Scanner;

public class Factorial_whileloop {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter the number:");
		int n=sc.nextInt();
		
		int factorial=1;
		int i=1;
		while(i<=n) {
			factorial=factorial*i;
			i++;
		}
		System.out.print(factorial);
		
		sc.close();
	}
}
