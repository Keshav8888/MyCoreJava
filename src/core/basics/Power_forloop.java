package core.basics;

import java.util.Scanner;

public class Power_forloop {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter the number:");
		int n=sc.nextInt();
		
		System.out.print("Enter the power value:");
		int pow=sc.nextInt();
		
		int total=1;
		
		for(int i=1;i<=pow;i++) {
			total=total*n;
		}
		System.out.print(total);
		
		
	}
}
