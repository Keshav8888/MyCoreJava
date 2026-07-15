package core.basics;

import java.util.Scanner;

public class Pattern13 {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter the row:");
		int row=sc.nextInt();
		
		for(int i=row;i>=1;i--) {
			for(int j=i;j<=row;j++) {
				System.out.print(j+" ");
			}
			System.out.println();
		}
	}
	
}

//output:
//5 
//4 5 
//3 4 5 
//2 3 4 5
//1 2 3 4 5 



