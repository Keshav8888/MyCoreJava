package core.basics;

import java.util.Scanner;

public class Pattern3 {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter row:");
		int row=sc.nextInt();
		
//		System.out.print("Enter column:");
//		int column=sc.nextInt();
		
		for(int i=row;i>=1;i--) {
			for(int j=1;j<=i;j++) {
				System.out.print(j+" ");
			}
			System.out.println();
		}
	}
}

//output:
//1 2 3 4 5 
//1 2 3 4 
//1 2 3 
//1 2 
//1 