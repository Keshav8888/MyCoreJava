package core.basics;

class consOverloading{
	
	private String gender,name; 
	private int salary,age;
	
	public consOverloading() {
		System.out.println("0 argument");
	}
	
	public consOverloading(String name) {
		this();
		this.name=name;
		System.out.println("1 argument");
	}
	
	public consOverloading(String name,int age) {
		this(name);
		this.age=age;
		System.out.println("2 argument");
	}
	
	public consOverloading(String name,int age,String gender) {
		this(name,age);
		this.gender=gender;
		System.out.println("3 argument");
	}
	
	public consOverloading(String name,int age,String gender,int salary) {
		this(name,age,gender);
		this.salary=salary;
		System.out.println("4 argument");
	}
	
	public void print() {
		System.out.println("Name is:"+name);
		System.out.println("Age is:"+age);
		System.out.println("Gender is:"+gender);
		System.out.println("Salary is:"+salary);
		System.out.println("----------");
	}
	
}


public class Constructor_Overloading {

	public static void main(String[] args) {
		
//	consOverloading c1=new consOverloading();
//	c1.print();
//	
//	consOverloading c2=new consOverloading("Keshav");
//	c2.print();
//	
//	consOverloading c3=new consOverloading("Keshav",24);
//	c3.print();
//	
//	consOverloading c4=new consOverloading("Keshav",24,"Male");
//	c4.print();
	
	consOverloading c5=new consOverloading("Keshav",24,"Male",40000);
	c5.print();
	
	}
}
