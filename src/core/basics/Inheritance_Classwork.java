package core.basics;

class car{
	String color, Brand;
	public void speed() {
		System.out.println("speed");
	}
	public void gear() {
		System.out.println("gear");
	}
}
class suv extends car{
	String name;
	public void speed() {
		System.out.println("speed");
	}
	public void gear() {
		System.out.println("gear");
	}
}
class sedan extends car{
	String speed;
	public void speed() {
		System.out.println("speed");
	}
	public void gear() {
		System.out.println("gear");
	}
}
class creta extends suv{
	String color;
}
class verna extends sedan{
	String color;
}


public class Inheritance_Classwork {
	public static void main(String[] args) {
		
		creta c=new creta();
		
		verna v=new verna();
	
	}	
}
