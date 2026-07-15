package core.basics;
import java.util.Scanner;

public class Function_MaxofFour {

	public static void Max(int a,int b,int c,int d) {
		int max = (a > b ? a : b);
        max = (max > c ? max : c);
        max = (max > d ? max : d);
        System.out.print("Maximum is:"+max);
	}
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter a:");
		int a=sc.nextInt();
		System.out.print("Enter b:");
		int b=sc.nextInt();
		System.out.print("Enter c:");
		int c=sc.nextInt();
		System.out.print("Enter d:");
		int d=sc.nextInt();
		
		Max(a,b,c,d);
		
		sc.close();	
	}
}
