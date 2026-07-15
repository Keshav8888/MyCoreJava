package core.basics;

import java.util.Scanner;

public class PatternE {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter the row:");
		char row=sc.next().charAt(0);
		
		for(char i=row;i>=1;i--) {
			for(char j='A';j<=i;j++) {
				System.out.print(i+" ");
			}
			System.out.println();
		}
		
	}
}

//output:
//E E E E E  
//D D D D 
//C C C 
//B B  
//A


