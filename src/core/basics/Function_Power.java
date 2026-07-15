package core.basics;
import java.util.Scanner;

public class Function_Power {

	//Using void return type means printing inside Power function
	
	public static void Power(int n,int pow) {
		int power=1;
		for(int i=1;i<=pow;i++) {
			power=power*n;
		}
		System.out.print(power);
	}
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter a number:");
		int n=sc.nextInt();
		System.out.print("Enter the power:");
		int pow=sc.nextInt();
		
		Power(n,pow);
		
		sc.close();	
}
	
	//Using int return type means returning inside Power function
	
//	public static int Power(int n,int pow) {
//		int power=1;
//		for(int i=1;i<=pow;i++) {
//			power=power*n;
//		}
//		return power;
//	}
//	public static void main(String[] args) {
//		
//		Scanner sc=new Scanner(System.in);
//		System.out.print("Enter a number:");
//		int n=sc.nextInt();
//		System.out.print("Enter the power:");
//		int pow=sc.nextInt();
//		
//		System.out.print(Power(n,pow));
//		
//		}
}
