package core.basics;

class Carr{
	private String name;
	private final Engine engine;
	private Driver driver;
	
	public Carr() {   //Car class constructor
		
//		Strong Association(Composition)
		engine =new Engine(4000,320);
		System.out.println("Cars Constructor");
	}
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name=name;
	}
	public Engine getEngine() {
		return engine;
	}
//	public void setEngine(Engine engine) {
//		this.engine=engine;  
//	}
	public Driver getDriver() {
		return driver;
	}
	public void setDriver(Driver driver) {
		this.driver=driver;
	}
	@Override  //Override overrides the toString() from the parent class "Object"
	public String toString() {
		System.out.println("Cars toString()");
		return "Carr=[Car="+name+",Engine="+engine+",Driver="+driver+"]";
	}
}
	class Engine{
		private int hp,torque;
		
		public Engine(int hp,int torque) { //Engine class constructor
			super(); //not mandatory because parent class for Engine is not created. Hence,its parent is 'Object',so Java automatically inserts super()
			this.hp=hp;
			this.torque=torque;
			System.out.println("Engines Constructor");
		}
		@Override
		public String toString() {
			System.out.println("Engines toString()");
			return " engine[Horse Power="+hp+",Torque="+torque+"]";
		}
	}
	class Driver{
		private String name,address;
		
		public Driver(String name,String address) {  //Driver class constructor
			super(); //not mandatory because parent class for Driver is not created. Hence,its parent is 'Object',so Java automatically inserts super()
			this.name=name;
			this.address=address;
			System.out.println("Drivers Constructor");
		}
		@Override
		public String toString() {
			System.out.println("Drivers toString()");
			return " driver[Name="+name+",Address="+address+"]";
		}
	}


public class OOPS_Association {
	public static void main(String args[]) {
		
//		Driver d=new Driver("Ashok","Noida");
		
		Carr c1=new Carr();
		System.out.println(c1);//printing the object(c1) means printing the code for toString method
	
		c1.setName("Tesla");
		
		Driver d=new Driver("Ashok","Noida");
		c1.setDriver(d);
		System.out.println(c1);
	}
}
