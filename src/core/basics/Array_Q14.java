//write a program to find and count an element in Single Dimensional Array size 8

package core.basics;

import java.util.Scanner;

public class Array_Q14 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		int arr[]=new int[8];
		
		System.out.println("Enter the 8 elements in the array:");
		for(int i=0;i<8;i++) {
			arr[i]=sc.nextInt();
		}
		System.out.println("Enter the element you want to find:");
		int searchElement=sc.nextInt();
		
		int count=0;
			for(int i=0;i<8;i++) {
			if(arr[i]==searchElement) {
				count++;
			}
		}
			if(count>0) {
				System.out.println("Element "+searchElement+" found!!");
				System.out.println("Founded element occures "+count+" times");
			}else {
				System.out.println("Element not found!!");
			}
		
		sc.close();
	}

}
