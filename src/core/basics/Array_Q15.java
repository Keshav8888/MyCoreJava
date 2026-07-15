//write a program to replace an element in Single Dimensional Array by 0 size 8

package core.basics;

import java.util.Scanner;

public class Array_Q15 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		int arr[]=new int[8];
		
		System.out.println("Enter the 8 elements in the array:");
		for(int i=0;i<8;i++) {
			arr[i]=sc.nextInt();
		}
		System.out.println("Enter the element you want to replace:");
		int replaceElement=sc.nextInt();
		
			for(int i=0;i<8;i++) {
			if(arr[i]==replaceElement) {
				arr[i]=0;
			}
		}

			System.out.println("All elements after replacing an element by 0 are:");
			for(int i=0;i<8;i++) {
			System.out.print(arr[i]+" ");
			}
		
		sc.close();
	}

}
