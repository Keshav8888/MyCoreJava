package core.basics;

public class UnaryOperators {

	public static void main(String[] args) {
		
//		int n=100;
//		System.out.println(n++);
//		100 will be printed and the value will be incremented by 1 that is now 101
//		System.out.println(n); 
//		101 as output as 101 is now stored in n
		
//		int n=100;
//		System.out.println(++n);
//		101 will be printed as the ++ increments the value of n=100 from n=101
		
		int n=100;
		System.out.println(++n); //101
		System.out.println(n++); //101 102
		System.out.println(--n); //101
		System.out.println(n--); //101 100
		System.out.println(n++); //100 101
		System.out.println(++n); //102 
		System.out.println(++n); //103
		System.out.println(n--); //103 102
		System.out.println(n); //102
		System.out.println(++n); //103
		System.out.println(n++); //103 104
		System.out.println(n--); //104 103
		System.out.println(--n); //102
		System.out.println(--n); //101
		System.out.println(n--); //101 100
		System.out.println(n++); //100 101
		System.out.println(--n); //100
		System.out.println(n++); //100 101
		System.out.println(n); //101
		System.out.println(n++); //101 102
		System.out.println(n); //102
	}
}
	

