//write a program to display squares of all elements in Single Dimensional Array size 8

package core.basics;

import java.util.Scanner;

public class Array_Q4 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		int arr[]=new int[8];
		
		System.out.println("Enter the 8 elements in the array:");
		for(int i=0;i<8;i++) {
			arr[i]=sc.nextInt();
		}
		System.out.println("Squares of all numbers are:");
		for(int i=0;i<8;i++) {
			System.out.print(arr[i]*arr[i]+" ");
		}
		
		sc.close();

	}

}
