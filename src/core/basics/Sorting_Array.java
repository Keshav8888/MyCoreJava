package core.basics;

import java.util.Scanner;

public class Sorting_Array {
	
	public static void Sorting(int arr[]) {
		for(int i=0;i<arr.length-1;i++) {
			for(int j=i+1; j<arr.length; j++) {
			if(arr[i]>arr[j]) {
				int temp;
				temp=arr[i];
				arr[i]=arr[j];
				arr[j]=temp;
			}
		}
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
		
		Sorting(arr);
		
		 System.out.println("Sorted array in Ascending Order is:");
	       for(int i=0; i<n; i++) {
	    	   System.out.print(arr[i] + " ");
	       }
		
		sc.close();
	}
}
