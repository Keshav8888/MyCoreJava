package core.basics;

import java.util.Scanner;

public class LinearSearch_Array {
	
	public static void LinearSearch(int arr[],int searchElement) {
		int count=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==searchElement) {
				System.out.println("Element "+searchElement+" found at index:"+i);
				count++;
			}
		}
		 if(count==0) {
			 System.out.println("Entered element is not found.");
	     }
	}
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter the size of the array:");
		int n=sc.nextInt();
		
		int arr[]=new int[n];
		
		System.out.println("Enter the elements in the array:");
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		
		System.out.println("Enter the element to be searched:");
		int searchElement=sc.nextInt();
		
		LinearSearch(arr,searchElement);
		
		sc.close();
	}

}
