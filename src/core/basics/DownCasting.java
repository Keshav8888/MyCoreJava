package core.basics;

class animal{
	public void eat() {
		System.out.println("Animal is eating");
	}
}
class tiger extends animal{
	public void sleep() {
		System.out.println("Tiger is sleeping");
	}
}
public class DownCasting {
	public static void main(String[]args) {
		animal t=new tiger();  //upcasting
		tiger a=(tiger) t;     //downcasting
		a.sleep();
	}

}
