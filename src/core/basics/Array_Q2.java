//write a program to add all elements of Single Dimensional Array size 8

package core.basics;

import java.util.Scanner;

public class Array_Q2 {
	public static void main(String args[]) {
		Scanner sc=new Scanner(System.in);
		
		int arr[]=new int[8];
		
		System.out.println("Enter the 8 elements in the array:");
		for(int i=0;i<8;i++) {
			arr[i]=sc.nextInt();
		}
		
		int sum=0;
		for(int i=0;i<8;i++) {
			sum=sum+arr[i];
		}
		System.out.print("Their sum is:"+sum);
		
		sc.close();
	}

}
