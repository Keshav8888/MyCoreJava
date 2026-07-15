package core.basics;

abstract class laptop{ //abstract class
	
	public abstract void price();  //abstract method
}  
class hp extends laptop{
	@Override
	public void price() {
		System.out.println("hp is cheaper");
	}
}
class acer extends laptop{
	@Override
	public void price() {
		System.out.println("acer is comparatively costlier");
	}
}
 
public class Abstraction_abstractClasses {
	public static void main(String []args) {
		laptop h=new hp();
		h.price();
		
		laptop a=new acer();
		a.price();
	}
}
