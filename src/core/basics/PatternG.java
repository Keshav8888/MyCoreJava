package core.basics;

import java.util.Scanner;

public class PatternG {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter the row:");
		char row=sc.next().charAt(0);
		
		char x='A';
		for(char i='A';i<=row;i++) {
			for(char j='A';j<=i;j++) {
				System.out.print(x+" ");
				x++;
			}
			System.out.println();
		}
		
	}
}

//output:
//A  
//B C  
//D E F 
//G H I J

