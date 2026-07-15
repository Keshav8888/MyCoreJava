//write a program to find and count even and odd elements in Single Dimensional Array size 8

package core.basics;

import java.util.Scanner;

public class Array_Q11 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		int arr[]=new int[8];
		
		System.out.println("Enter the 8 elements in the array:");
		for(int i=0;i<8;i++) {
			arr[i]=sc.nextInt();
		}
		int evenCounter=0,oddCounter=0;
		 System.out.println("Even elements:");
	        for(int i=0;i<8;i++) {
	            if(arr[i]%2==0) {
	                System.out.print(arr[i] + " ");
	                evenCounter++;
	            }
	        }

	        System.out.println("\nOdd elements:");
	        for(int i=0;i<8;i++) {
	            if(arr[i]%2!=0) {
	                System.out.print(arr[i] + " ");
	                oddCounter++;
	            }
	        }
		System.out.println("\nNumber of Even elements are:"+evenCounter);
		System.out.println("Number of Odd elements are:"+oddCounter);

		sc.close();
	}

}
