package core.basics;

public class Array_1 {

	public static void main(String[] args) {
		int arr[]= {1,2,3,4,5,6};
		System.out.println("Size of Array is:"+arr.length);
		
		int sum=0;
		System.out.print("Elements in Array are:");
		for(int i=0;i<arr.length;i++) {
			sum=sum+arr[i];
			System.out.print(arr[i]+" ");
		}
		System.out.println("\nSum of Array is:"+sum);

	}

}
