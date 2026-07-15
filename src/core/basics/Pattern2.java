package core.basics;

import java.util.Scanner;

public class Pattern2 {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter row:");
		int row=sc.nextInt();
		
		System.out.print("Enter column:");
		int column=sc.nextInt();
		
		for(int i=1;i<=row;i++) {
			for(int j=1;j<=column;j++) {
				System.out.print(j+" ");
			}
			System.out.println();
		}
	}
}

//output:
//1 2 3 4 5 
//1 2 3 4 5 
//1 2 3 4 5 
//1 2 3 4 5 
//1 2 3 4 5 
