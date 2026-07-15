package core.basics;

import java.util.Scanner;

public class Star_Pattern6 {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter the rows:");
		int row=sc.nextInt();
		
		for(int i=1;i<=row;i++) {
			for(int space=i;space<row;space++) {
				System.out.print(" ");
			}
			for(int j=1;j<=(2*i-1);j++) {
				System.out.print("*");
			}
			System.out.println();
		}
	}
}

//output:
//    *
//   ***
//  *****
// *******
//*********
