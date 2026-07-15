package core.basics;

class animals{
	public void eat() {
		System.out.println("Animal is eating");
	}
}
class Lion extends animals{
	@Override
	public void eat() {
		System.out.println("Tiger is eating");
	}	
}
public class UpCasting {
	public static void main(String[] args) {
		animals l=new Lion(); //upcasting
		l.eat();
	}

}
