package core.basics;

import java.util.Scanner;

public class switchcase_vowel {
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter the letter:");
		char ch=sc.next().charAt(0);
		
		switch(ch) {
			case 'A':
				System.out.print(ch+" is vowel");
				break;
			case 'a':
				System.out.print(ch+" is vowel");
				break;
			case 'E':
				System.out.print(ch+" is vowel");
				break;
			case 'e':
				System.out.print(ch+" is vowel");
				break;
			case 'I':
				System.out.print(ch+" is vowel");
				break;
			case 'i':
				System.out.print(ch+" is vowel");
				break;
			case 'O':
				System.out.print(ch+" is vowel");
				break;
			case 'o':
				System.out.print(ch+" is vowel");
				break;
			case 'U':
				System.out.print(ch+" is vowel");
				break;
			case 'u':
				System.out.print(ch+" is vowel");
				break;
			default:
				System.out.print("Invalid Input!!");
				
				sc.close();	
				
		}
	}	
}
