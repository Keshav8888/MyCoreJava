package core.basics;

import java.util.Scanner;

public class Insertion_Array {
	
	public static int[] insert(int arr[],int position,int value) {
		
		int newArr[] = new int[arr.length+1];
		
		// Coping the elements
		for (int i=0; i<position-1; i++) {
            newArr[i] = arr[i];
        }

        // Insert value at given position
        newArr[position-1] = value;

        // Shifting remaining elements
        for (int i=position; i<newArr.length; i++) {
            newArr[i] = arr[i-1];
        }
		return newArr;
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
		
		System.out.println("Enter the position where to insert:");
		int position=sc.nextInt();
		
		System.out.println("Enter the value to be inserted:");
		int value=sc.nextInt();

		 arr = insert(arr, position, value);
		 
		System.out.println("Array after insertion:");
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i]+" ");
		}
		
		sc.close();
	}

}
