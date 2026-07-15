package core.basics;

import java.util.Scanner;

public class Pattern10 {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter the row:");
		int row=sc.nextInt();
		
		for(int i=row;i>=1;i--) {
			for(int j=i;j>=1;j--) {
				System.out.print(j+" ");
			}
			System.out.println();
		}
		
		sc.close();	
	}
	
}

//output:
//5 4 3 2 1 
//4 3 2 1  
//3 2 1 
//2 1 
//1 

