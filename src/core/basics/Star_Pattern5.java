package core.basics;

import java.util.Scanner;

public class Star_Pattern5 {
    public static void main(String[] args) {
       
    	Scanner sc=new Scanner(System.in);
    	System.out.print("Enter the row:");
    	int row=sc.nextInt();

        for (int i = 1; i <= row; i++) {
            for (int space = i; space< row; space++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}

//output:
//    * 
//   * * 
//  * * * 
// * * * * 
//* * * * * 
