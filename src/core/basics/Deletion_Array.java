package core.basics;

import java.util.Scanner;

public class Deletion_Array {

public static void delete(int arr[],int index) {
		
		int newArr[] = new int[arr.length-1];
		
		// Coping the elements
		for (int i=0; i<index; i++) {
            newArr[i] = arr[i];
        }

        // Shifting remaining elements
        for (int i=index; i<newArr.length; i++) {
            newArr[i] = arr[i+1];
        }
        
        System.out.println("Array after deletion:");
        for (int i=0; i<newArr.length; i++) {
            System.out.print(newArr[i] + " ");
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
		
		System.out.println("Enter the index to be deleted:");
		int index=sc.nextInt();

		 if (index < 0 || index >= arr.length) {
			 System.out.println("Invalid index!!");
		 } else {
			 delete(arr, index);
	     }
		
		sc.close();
	}
}
