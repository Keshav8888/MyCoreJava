package core.basics;

import java.util.Scanner;

public class Switchcase_Calculate {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter n1:");
		int n1=sc.nextInt();
		
		System.out.print("Enter n2:");
		int n2=sc.nextInt();
		
		System.out.print("Enter an Arithmetic operator b/w (+,-,*,/,%):");
		char ch=sc.next().charAt(0);
		
		switch(ch) {
		
		case '+':
			System.out.print(n1+n2);
			break;
		case '-':
			System.out.print(n1-n2);
			break;
		case '*':
			System.out.print(n1*n2);
			break;
		case '/':
			System.out.print(n1/n2);
			break;
		case '%':
			System.out.print(n1%n2);
			break;
		default:
			System.out.print("Invalid Input!!");
		
		}
		sc.close();
		
		
	}
	
}
