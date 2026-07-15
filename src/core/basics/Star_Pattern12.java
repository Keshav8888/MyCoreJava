package core.basics;

import java.util.Scanner;

public class Star_Pattern12 {

	 public static void main(String[] args) {

	    Scanner sc=new Scanner(System.in);
			
		System.out.print("Enter the range:");
		int n=sc.nextInt();
		
		for(int i=1;i<=n;i++) {
			for(int j=1; j<=5;j++) {
				if(i== n || j==n || i+j==6) {
					System.out.print("*");
				}else {
					System.out.print(" ");
				}
			}
			System.out.println();
		}
	 }
}

//output:
//    *
//   **
//  * *
// *  *
//*****