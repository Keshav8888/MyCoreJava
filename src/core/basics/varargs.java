package core.basics;

public class varargs {

	public static void printArr(String name,int... varArgs) {
		for(int i=0;i<varArgs.length;i++) {
			System.out.print(varArgs[i]+" ");
		}
		System.out.println();
	}
	
	public static void main(String[] args) {

		printArr("Hello1",12,14,24,56);
		printArr("Hello2",23,98,14,24,56);
		printArr("Hello3",12,14,56);
		printArr("Hello4",65,12,14,24,56,49);
	}
	
}
