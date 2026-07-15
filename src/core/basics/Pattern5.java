package core.basics;

import java.util.Scanner;

public class Pattern5 {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter row:");
		int row=sc.nextInt();
		
//		System.out.print("Enter column:");
//		int column=sc.nextInt();
		
		for(int i=row;i>=1;i--) {
			for(int j=1;j<=i;j++) {
				System.out.print(i+" ");
			}
			System.out.println();
		}
	}
}

//output:
//5 5 5 5 5 
//4 4 4 4 
//3 3 3 
//2 2 
//1 
