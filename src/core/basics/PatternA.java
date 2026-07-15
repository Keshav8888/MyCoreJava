package core.basics;

import java.util.Scanner;

public class PatternA {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter the row:");
		char row=sc.next().charAt(0);
		
		for(char i='A';i<=row;i++) {
			for(char j='A';j<=row;j++) {
				System.out.print(i+" ");
			}
			System.out.println();
		}
		
	}
}

//output:
//A A A A A 
//B B B B B 
//C C C C C 
//D D D D D 
//E E E E E 
