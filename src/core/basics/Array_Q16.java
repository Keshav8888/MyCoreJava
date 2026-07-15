//write a program to change the search elements in Single Dimensional Array size 8

package core.basics;

import java.util.Scanner;

public class Array_Q16 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		int arr[]=new int[8];
		
		System.out.println("Enter the 8 elements in the array:");
		for(int i=0;i<8;i++) {
			arr[i]=sc.nextInt();
		}
		System.out.println("Enter the element you want to change:");
		int searchElement=sc.nextInt();
		
		System.out.println("Enter the new element:");
		int newElement=sc.nextInt();
		
			for(int i=0;i<8;i++) {
			if(arr[i]==searchElement) {
				arr[i]=newElement;
			}
		}

			System.out.println("All elements after changing search element by new element are:");
			for(int i=0;i<8;i++) {
			System.out.print(arr[i]+" ");
			}
		
		sc.close();
	}

}
