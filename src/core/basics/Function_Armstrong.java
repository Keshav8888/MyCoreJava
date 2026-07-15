package core.basics;
import java.util.Scanner;

public class Function_Armstrong {

		public static int digitCounter(int n) {
			int count = 0;
			while (n > 0) {
				count++;
				n = n / 10;
			}
			return count;
		}

		public static int power(int n, int p) {
			
			int pow = 1;
			for (int i = 1; i <= p; i++) {
				pow = pow * n;
			}
			return pow;
		}

		public static void isArmstrong(int n) {
			
			int dig = digitCounter(n);
			int sum = 0,actualNo = n;
			while(n > 0)
			{
				int rem = n % 10;
				
				sum = sum + power(rem,dig);
				
				n = n/10;
			}
			
			if( sum == actualNo)
			{
				System.out.println("Armstrong");
			}else {
				System.out.println("Not Armstrong");
			}
		}
		public static void main(String[] args) {
			
			Scanner sc=new Scanner(System.in);
			
			System.out.print("Enter the number:");
			int n=sc.nextInt();
			
			isArmstrong(n);

			sc.close();	
		}
		
}
