package core.basics;

import java.util.Scanner;

public class Prime_whileloop {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the number:");
		int n=sc.nextInt();
		
		int i=1;
		int counter=0;
		while(i<=n) {
			if(n%i==0) {
			counter++;
			}
			i++;
		}
		
		if(counter==2) {
			System.out.print("Prime");
		}else {
			System.out.print("Not Prime");
		}
	}
}
