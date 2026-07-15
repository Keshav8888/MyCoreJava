//write a program to reverse then display Single Dimensional Array size 8

package core.basics;

import java.util.Scanner;

public class Array_Q21 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		int arr[]=new int[8];
		
		System.out.println("Enter the 8 elements in the array:");
		for(int i=0;i<8;i++) {
			arr[i]=sc.nextInt();
		}

			System.out.println("All elements after reversing the array are:");
			for(int i=7;i>=0;i--) {
			System.out.print(arr[i]+" ");
			}
		
		sc.close();
	}
}
