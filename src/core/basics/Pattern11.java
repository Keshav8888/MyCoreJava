package core.basics;

import java.util.Scanner;

public class Pattern11 {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter the row:");
		int row=sc.nextInt();
		
		for(int i=1;i<=row;i++) {
			for(int j=5;j>=i;j--) {
				System.out.print(i+" ");
			}
			System.out.println();
		}
	}
	
}

//output:
//1 1 1 1 1 
//2 2 2 2  
//3 3 3 
//4 4  
//5


