package core.basics;

import java.util.Scanner;

public class Palindrome_forloop {
	public static void main(String [] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter the number:");
		int n=sc.nextInt();
		
		int palindrome=n;
		int reverse=0;
		
		for(;n>0;) {
			int rem=n%10;
			reverse=reverse*10+rem;
			n=n/10;
		}
		System.out.println(reverse);
		
		if(palindrome==reverse) {
			System.out.print("Number is palindrome.");
		}else {
			System.out.print("Number is not palindrome.");
		}
		
		sc.close();	
	}
}
