package core.basics;

class isstatic{
	
	int age;
	static String name;
	
	public void m1() {
		s1();
		s2();
		m2();
		System.out.println(age);
		System.out.println(name);
	}
	public void m2() {
		
	}
	public static void s1() {
		//m1(); //cannot access
//		m2();
		s2();
//		System.out.println(age);
		System.out.println(name);
	}
	public static void s2() {

	}
	
}


public class Static_nonStatic_Methods {
	public static void main(String[] args) {
		
	}
}
