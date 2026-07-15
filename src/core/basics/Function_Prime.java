package core.basics;

import java.util.Scanner;

public class Function_Prime {

	//Using void return type means printing inside Prime function
	
	public static void Prime(int n) {
		int count=0;
		for(int i=1;i<=n;i++) {
			if(n%i==0) {
				count++;
			}
		}
			if(count==2) {
				System.out.print("It is prime number");
			}else {
				System.out.print("It is not prime number");
			}
	}
	
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter the number:");
		int n=sc.nextInt();
		
		Prime(n);
		
		sc.close();	
	}
	
	//Using int return type means returning inside Prime function
	
//	public static int Prime(int n) {
//		int count=0;
//		for(int i=1;i<=n;i++) {
//			if(n%i==0) {
//				count++;
//			}
//		}
//			if(count==2) {
//				return 1;
//			}else {
//				return 0;
//			}
//	}
//	
//	public static void main(String[] args) {
//		
//		Scanner sc=new Scanner(System.in);
//		
//		System.out.print("Enter the number:");
//		int n=sc.nextInt();
//		
//		if(Prime(n)==1) {
//			System.out.print("It is prime");
//		}else {
//			System.out.print("It is not prime");
//		}
//	}
	
}
	
	

