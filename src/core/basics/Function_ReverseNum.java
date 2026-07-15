package core.basics;

import java.util.Scanner;

public class Function_ReverseNum {

	//Using void return type means printing inside Reverse function
	
	public static void Reverse(int n) {
		int reverse=0;
		while(n>0) {
			int rem=n%10;
			reverse=reverse*10+rem;
			n=n/10;
		}
		System.out.print(reverse);
	}
	public static void main(String[]args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter a number:");
		int n=sc.nextInt();
		
		Reverse(n);
		
		sc.close();	
	}
	
	//Using int return type means returning inside Reverse function
	
//	public static int Reverse(int n) {
//		int reverse=0;
//		while(n>0) {
//			int rem=n%10;
//			reverse=reverse*10+rem;
//			n=n/10;
//		}
//		return reverse;
//	}
//	public static void main(String[]args) {
//		
//		Scanner sc=new Scanner(System.in);
//		
//		System.out.print("Enter a number:");
//		int n=sc.nextInt();
//		
//		System.out.print(Reverse(n));
//	}
}
