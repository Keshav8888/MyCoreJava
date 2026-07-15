//write a program to multiply even by 2 and odd by 3 in Single Dimensional Array size 8

package core.basics;

import java.util.Scanner;

public class Array_Q10 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		int arr[]=new int[8];
		
		System.out.println("Enter the 8 elements in the array:");
		for(int i=0;i<8;i++) {
			arr[i]=sc.nextInt();
		}
		for(int i=0;i<8;i++) {
			if(arr[i]%2==0) {
				arr[i]=arr[i]*2;	
			}else {
				arr[i]=arr[i]*3;
			}
		}
		System.out.println("Elements after multiplying even by 2 and odd by 3:");
		for(int i=0;i<8;i++) {
			System.out.print(arr[i]+" ");
		}
		
		sc.close();
	}

}
