//write a program to multiply all elements of Single Dimensional Array size 12

package core.basics;

import java.util.Scanner;

public class Array_Q3 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		int arr[]=new int[12];
		
		System.out.println("Enter the 12 elements in the array:");
		for(int i=0;i<12;i++) {
			arr[i]=sc.nextInt();
		}
		
		int result=1;
		for(int i=0;i<12;i++) {
			result=result*arr[i];
		}
		System.out.print("Multiplication result is:"+result);
		
		sc.close();

	}

}
