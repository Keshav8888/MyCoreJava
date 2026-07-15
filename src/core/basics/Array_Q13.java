//write a program to replace even by 0 and odd by 1 element in Single Dimensional Array size 5

package core.basics;

import java.util.Scanner;

public class Array_Q13 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		int arr[]=new int[5];
		
		System.out.println("Enter the 5 elements in the array:");
		for(int i=0;i<5;i++) {
			arr[i]=sc.nextInt();
		}
		for(int i=0;i<5;i++) {
			if(arr[i]%2==0) {
				arr[i]=0;
			}else {
				arr[i]=1;
			}
		}
		System.out.println("Elements after replacing even by 0 and odd by 1 are:");
		for(int i=0;i<5;i++) {
		System.out.print(arr[i]+" ");
		}
		
		sc.close();
	}

}
