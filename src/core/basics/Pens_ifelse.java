package core.basics;

import java.util.Scanner;

public class Pens_ifelse {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter the cost of pen:");
		int pen=sc.nextInt();
		
		int totalcost=pen*70;
		System.out.println("Total Cost="+totalcost);
		
		if(totalcost>1000) {
			double discount=totalcost*0.2;
			System.out.println("Discount given:"+discount);
			System.out.print("Final price:"+(totalcost-discount));
		}
		else {
			double discount=totalcost*0.1;
			System.out.println("Discount given:"+discount);
			System.out.print("Final price:"+(totalcost-discount));
		}
		sc.close();
	}
}
