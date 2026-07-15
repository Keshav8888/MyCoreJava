package core.basics;

import java.util.Scanner;

public class Table_whileloop {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		
		int i=1;
		while(i<=10) {
			System.out.print(n+"*"+i+"="+n*i);
			i++;
		}
		
		sc.close();	
	}
}
