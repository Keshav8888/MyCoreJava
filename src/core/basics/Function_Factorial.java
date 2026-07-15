package core.basics;

import java.util.Scanner;

public class Function_Factorial {

	//Using void return type means printing inside Factorial function
	
	public static void Factorial(int n) {
		int factorial=1;
		for(int i=1;i<=n;i++) {
			factorial=factorial*i;
		}
		System.out.print(factorial);
	}
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter a number:");
		int n=sc.nextInt();
		
		Factorial(n);
		
		sc.close();	
	}
	
	//Using int return type means returning inside Factorial function
	
//	public static int Factorial(int n) {
//		int factorial=1;
//		for(int i=1;i<=n;i++) {
//			factorial=factorial*i;
//		}
//		return factorial;
//	}
//	public static void main(String[] args) {
//		
//		Scanner sc=new Scanner(System.in);
//		
//		System.out.print("Enter a number:");
//		int n=sc.nextInt();
//		
//		System.out.print(Factorial(n));
//	}
	
	
}
