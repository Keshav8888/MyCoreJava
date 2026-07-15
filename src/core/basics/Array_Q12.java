//write a program to add all even and odd elements of Single Dimensional Array size 8

package core.basics;

import java.util.Scanner;

public class Array_Q12 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		int arr[]=new int[8];
		
		System.out.println("Enter the 8 elements in the array:");
		for(int i=0;i<8;i++) {
			arr[i]=sc.nextInt();
		}
		int evenSum=0,oddSum=0;
		for(int i=0;i<8;i++) {
			if(arr[i]%2==0) {
				evenSum=evenSum+arr[i];
			}else {
				oddSum=oddSum+arr[i];
			}
		}
		System.out.println("Sum of all even elements are:"+evenSum);
		System.out.println("Sum of all odd elements are:"+oddSum);

		sc.close();
	}
}
