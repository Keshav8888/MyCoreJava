package core.basics;

public class ForEachLoop {

	public static void printArr(int arr[]) {
		
		for(int n:arr) {
			System.out.println(n);
		}
	}
	
	public static void main(String[] args) {
		
		int arr[] = new int[] {1,2,3,4,5};
		printArr(arr);
	}
	
}
