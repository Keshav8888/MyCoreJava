//write a program to display all elements even position of Single Dimensional Array size 8

package core.basics;

import java.util.Scanner;

public class Array_Q5 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		int arr[]=new int[8];
		
		System.out.println("Enter the 8 elements in the array:");
		for(int i=0;i<8;i++) {
			arr[i]=sc.nextInt();
		}
		System.out.println("Elements at even position are:");
		for(int i=1;i<8;i+=2) {
			System.out.print(arr[i]+" ");
		}
		
		sc.close();
	}

}
