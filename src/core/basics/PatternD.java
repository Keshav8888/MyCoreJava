package core.basics;

import java.util.Scanner;

public class PatternD {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter the row:");
		char row=sc.next().charAt(0);
		
		for(char i='A';i<=row;i++) {
			for(char j='A';j<=i;j++) {
				System.out.print(i+" ");
			}
			System.out.println();
		}
		
	}
}

//output:
//A 
//B B  
//C C C 
//D D D D  
//E E E E E


