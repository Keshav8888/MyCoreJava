package core.basics;

import java.util.Scanner;
public class Grade_ladderif {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter the marks:");
		int marks=sc.nextInt();
		
		if(marks>=90 && marks<=100) {
			System.out.print("A+ Grade");
		}
		else if(marks>=70 && marks<=89) {
			System.out.print("B+ Grade");
		}
		else if(marks>=60 && marks<=69) {
			System.out.print("First");
		}
		else if(marks>=33 && marks<=59) {
			System.out.print("Just Pass");
		}
		else if(marks>=0 && marks<=32) {
			System.out.print("Fail");
		}
		else {
			System.out.print("Invalid Input!!");
		}
		sc.close();
	}
	}
