package core.basics;

import java.util.Scanner;

public class Pattern12 {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter the row:");
		int row=sc.nextInt();
		
		for(int i=1;i<=row;i++) {
			for(int j=i;j<=row;j++) {
				System.out.print(j+" ");
			}
			System.out.println();
		}
	}
	
}

//output:
//1 2 3 4 5 
//2 3 4 5 
//3 4 5 
//4 5
//5 


