package core.basics;

import java.util.Scanner;

public class Function_Factor {
	
	//Using void return type means printing inside Factor function
	
//	public static void Factor(int n){
//		for(int i=1;i<=n;i++) {
//			if(n%i==0) {
//				System.out.print(i+" ");
//			}
//		}
//	}
//	public static void main(String[] args) {
//		Scanner sc=new Scanner(System.in);
//		
//		System.out.print("Enter the number:");
//		int n=sc.nextInt();
//		
//		Factor(n);
//	}
	
	//Using int return type means returning inside Factor function
	
	public static int Factor(int n){
		for(int i=1;i<=n;i++) {
			if(n%i==0) {
				System.out.print(i+" ");
			}
		}
		return 0;
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter the number:");
		int n=sc.nextInt();
		
		Factor(n);
		
		sc.close();	
	}
}
