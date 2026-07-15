package core.basics;

import java.util.Scanner;

public class Function_StrongNo {
	
	public static int Factorial(int n) {
		int fact=1;
		for(int i=1;i<=n;i++) {
			fact=fact*i;
		}
		return fact;
	}
		
	public static void Strong(int n) {
		int sum=0;
		int original=n;
		
		while(n>0) {
			int lastdigit=n%10;
			sum=sum+Factorial(lastdigit);
			n=n/10;
		}
		
		if( sum == original){
			System.out.println("It is Strong Number");
		}else {
			System.out.println("It is not Strong Number");
		}
	}

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the number:");
		int n=sc.nextInt();
		
		Strong(n);
		
		sc.close();
	}
}
