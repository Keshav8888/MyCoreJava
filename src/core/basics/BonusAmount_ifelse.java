package core.basics;

import java.util.Scanner;
public class BonusAmount_ifelse {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter the Salary:");
		int salary = sc.nextInt();
		
		System.out.print("Enter the year of service:");
		int service=sc.nextInt();
		
		if(service>5) {
			System.out.print("Net bonus amount: "+(salary+(salary*0.05)));
		}
		else {
			System.out.print("Not eligible for bonus,do more service.");
		}
		sc.close();
	}
}
