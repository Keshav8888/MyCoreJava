package core.basics;

import java.util.Scanner;

public class BinarySearch_Array {

	public static void BinarySearch(int arr[],int searchElement) {
		  int low = 0;
	      int high = arr.length - 1;

	        while(low<=high) {
	            int mid=(low+high)/2;

	            if(arr[mid]==searchElement) {
	                System.out.println("Element "+searchElement+" found at index:"+mid);
	                return;  //means exit the method immediately,when element is found(it prevents the loop from continuing).
	            }
	            
	            if(searchElement<arr[mid]) {
	                high=mid-1;
	            }else{
	                low=mid+1;
	            }
	        }
	        System.out.println("Entered element is not found.");
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter the size of the array:");
		int n=sc.nextInt();
		
		int arr[]=new int[n];
		
		System.out.println("Enter the sorted elements in the array:");
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		
		System.out.println("Enter the element to be searched:");
		int searchElement=sc.nextInt();
		
		BinarySearch(arr,searchElement);
		
		sc.close();
	}
}
