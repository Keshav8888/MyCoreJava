package core.basics;

public class AutoBoxing_UnBoxing_WrapperClass {
	public static void main(String args[]) {
		
//	AutoBoxing and UnBoxing
	int n=300;   //initializing value in int(primitive)
	Integer i1=100;  //initializing value in i1, that is Object of Integer(Wrapper class)
	
	Integer i2=n;  //Auto boxing(int to Integer)
	int p=i1;     //Auto Un-boxing(Integer to int)
	
	System.out.println(p);
	System.out.println(i2);
	
//	Boxing and UnBoxing
//	int n=300;	
//	Integer i1=new Integer(100);
	
//	Integer i2=Integer.valueOf(n);  //boxing
//	int p=i1.intValue();  //Un-boxing
	
//	System.out.println(p);
//	System.out.println(i2);
}
}
