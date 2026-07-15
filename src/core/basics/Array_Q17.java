//write a program to find prime number in Single Dimensional Array elements size 8

package core.basics;

import java.util.Scanner;

public class Array_Q17 {
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	
			int arr[]=new int[8];
			
			System.out.println("Enter the 8 elements in the array:");
			for(int i=0;i<8;i++) {
				arr[i]=sc.nextInt();
			}
			
			System.out.println("Prime number in this array is:");
			for(int i=0;i<8;i++) {
				int num=arr[i];
				int count=0;
				
			for(int j=1;j<=num;j++) {
				if(num%j==0) {
					count++;
				}
			}
				if(count==2) {
					System.out.print(num+" ");
				}
			}
			
			sc.close();
		}
	}
