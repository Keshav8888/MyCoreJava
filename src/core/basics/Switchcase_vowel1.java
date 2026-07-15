package core.basics;

import java.util.Scanner;

public class Switchcase_vowel1 {
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter the letter:");
		char ch=sc.next().charAt(0);
		
		switch(ch) {
		case 'A': case 'a': case 'E': case 'e': case 'I': case 'i': case 'O': case 'o': case 'U': case 'u':
			
			System.out.print(ch+" is vowel");
			break;
			
			default:
				System.out.print("Invalid Input!!");
		}
		sc.close();
		
	}

}
