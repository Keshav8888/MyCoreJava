package core.basics;

import java.util.Scanner;

public class Pattern1 {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter row:");
		int row=sc.nextInt();
		
		System.out.print("Enter column:");
		int column=sc.nextInt();
		
		for(int i=1;i<=row;i++) {
			for(int j=1;j<=column;j++) {
				System.out.print(i+" ");
			}
			System.out.println();
		}
		sc.close();
	}
}

//output:
//1 1 1 1 1 
//2 2 2 2 2 
//3 3 3 3 3 
//4 4 4 4 4 
//5 5 5 5 5 
