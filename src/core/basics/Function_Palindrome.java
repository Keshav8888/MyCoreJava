package core.basics;
import java.util.Scanner;

public class Function_Palindrome {

	public static void Palindrome(int n) {
		int reverse=0;
		int palindrome=n;
		while(n>0) {
			int rem=n%10;
			reverse=reverse*10+rem;
			n=n/10;
		}
		
		System.out.println(reverse);
		
	if(reverse==palindrome) {
		System.out.println("It is palindrome.");
	}else {
		System.out.print("It is not palindrome.");
	}
}
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter the number:");
		int n=sc.nextInt();
		
		Palindrome(n);
		
		sc.close();	
		
	}
}
