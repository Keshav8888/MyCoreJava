package core.basics;

public class ArithmeticOperators {

	public static void main(String[] args) {
		// TODO Auto-generated method stub 
		
		
		int a=10, b=5;
		System.out.println("sum of a and b is: "+a+b); 
//		will give 105 because precedency is from left to right
		System.out.println("sum of a and b is: "+(a+b));
//		will give 15 as output as precedency is from right to left because of bracket
//		System.out.println("sub of a and b is: "+a-b);  will give error because string and int cannot be substracted("sub of a and b is: 10"-b)
		System.out.println("sub of a and b is: "+(a-b));
//		will give 5 as output as precedency is from right to left because of bracket
		System.out.println("mul of a and b is: "+a*b);
		System.out.println("div of a and b is: "+a/b);
		System.out.println("mod of a and b is: "+a%b);
//		no brackets needed to calculate '*' '/' '%' values because they have higher precedency than '+' 
	
	
		//System.out.println(2 + 200 - 33 / 5 * 2 + 3 - 5 % 1 * 2 + 4 - 2 * 3 / 4 + 10);
//		'33 / 5 * 2 = 12', '5 % 1 * 2 = 0', '2 * 3 / 4 = 1', at first this will execute due to higher precedency('*','/','%')
//		then this '2 + 200 - 12 + 3 - 0 + 4 -1 + 10' will give 206 as result
		
//		System.out.println(9 * 3 - 2 + 5 % 1 + 23 - 200 - 33 / 5 * 2 + 3 * 2 + 4 - 2 * 3 / 4 + 10);
//		-145 as output
	
	}

}
