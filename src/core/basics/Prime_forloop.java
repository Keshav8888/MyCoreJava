package core.basics;

import java.util.Scanner;

public class Prime_forloop {
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter the number:");
		int n=sc.nextInt();
		
		int counter=0; 
			for(int i=1;i<=n;i++) {
				if(n%i==0) {
					counter++;
				}
			}
//			System.out.println(counter);
				if(counter==2) {
					System.out.print("is prime");
				}else {
					System.out.print("not  prime");
				}
	}
}
