//write a program to add all prime number of Single Dimensional Array size 8

package core.basics;

import java.util.Scanner;

public class Array_Q20 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
			
				int arr[]=new int[8];
				int primeSum=0;
				
					System.out.println("Enter the 8 elements in the array:");
					for(int i=0;i<8;i++) {
						arr[i]=sc.nextInt();
					}
					for(int i=0;i<8;i++) {
						int num=arr[i];
						int count=0;
						
					for(int j=1;j<=num;j++) {
						if(num%j==0) {
							count++;
						}
					}
						if(count==2) {
							 primeSum = primeSum + num;
						}
					}
					System.out.print("Sum of all prime number's are:"+primeSum);
					
					sc.close();
		}
}
