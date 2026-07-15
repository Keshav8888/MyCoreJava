//write a program to input and display element of Single Dimensional Array size 15

package core.basics;

import java.util.Scanner;

public class Array_Q1 {
	public static void main(String args[]) {
		Scanner sc=new Scanner(System.in);
		
		int arr[]=new int[15];
		
		System.out.println("Enter the 15 elements in the array:");
		for(int i=0;i<15;i++) {
			arr[i]=sc.nextInt();
		}
		System.out.println("The elements are:");
		for(int i=0;i<15;i++) {
			System.out.print(arr[i]+" ");
		}
		sc.close();
	}
}
