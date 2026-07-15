package core.basics;

import java.util.Scanner;

public class PatternC {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter the row:");
		char row=sc.next().charAt(0);
		
		for(char i=row;i>=1;i--) {
			for(char j='A';j<=i;j++) {
				System.out.print(j+" ");
			}
			System.out.println();
		}
		
	}
}

//output:
//A B C D E
//A B C D  
//A B C  
//A B  
//A 


