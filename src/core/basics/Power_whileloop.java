package core.basics;

import java.util.Scanner;

public class Power_whileloop {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter the number:");
		int n=sc.nextInt();
		
		System.out.print("power:");
		int pow=sc.nextInt();
		
		int power=1;
		int i=1;
		while(i<=pow) {
			power=power*n;
			i++;
			}
		System.out.print(power);
	}
}
