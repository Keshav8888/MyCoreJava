package core.basics;

class Animal{
	String name;
	public Animal(String name) {
		this.name=name;
	}
	public void eat() {
		System.out.println(name+" is eating");
	}
}

class Tiger extends Animal{
	
	public Tiger(String name) {
		super(name);
	}
	
	@Override
	public void eat() {
		System.out.println(name+" is Non-veg");
	}
}

class Cow extends Animal{
	
	public Cow(String name) {
		super(name);
	}
	
	@Override
	public void eat() {
		System.out.println(name+" is veg");
	}
}

public class Method_Overriding {
	public static void main(String[] args) {
		
		Tiger t=new Tiger("Shera");
		t.eat();
		
		Cow c=new Cow("Jimmy");
		c.eat();
		
	}	
}
