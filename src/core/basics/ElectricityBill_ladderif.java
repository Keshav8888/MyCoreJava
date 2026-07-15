package core.basics;

import java.util.Scanner;

public class ElectricityBill_ladderif {

	public static void main(String [] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter the number of units:");
		int unit=sc.nextInt();
		
		if(unit>=1 && unit<=100) {
			System.out.print("your bill is:"+(unit*2));
		}
		else if(unit>=101 && unit<=200) {
			System.out.print("your bill is:"+((100*2)+((unit-100)*5)));
		}
		else if(unit>=201 && unit<=300) {
			System.out.print("your bill is:"+((100*2)+(100*5)+((unit-200)*7)));
		}
		else if(unit>=301 && unit<=400) {
			System.out.print("your bill is:"+((100*2)+(100*5)+(100*7)+((unit-300)*10)));
		}
		else if(unit>=401 && unit<=500) {
			System.out.print("your bill is:"+((100*2)+(100*5)+(100*7)+(100*10)+((unit-400)*12))); 
		}
		else if(unit>500) {
			System.out.print("your bill is:"+((100*2)+(100*5)+(100*7)+(100*10)+(100*12)+((unit-500)*15)));
		}
		else {
			System.out.print("Invalid Input!!");
		}
		
		sc.close();
		
		
	}
}
