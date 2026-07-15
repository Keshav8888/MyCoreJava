package core.basics;

class vehicle {
	
	public void brand() {
		System.out.println("brand");
	}
	public void color() {
		System.out.println("color");
	}
}
	//Audi inherits vehicle -> Single-level(Audi is child of vehicle)
	class Audi extends vehicle{
		public void brake() {
			System.out.println("brake");
		}
		public void clutch() {
			System.out.println("clutch");
		}
	}
	
	//BMW inherits Audi -> Multi-level(Audi inherits vehicle and BMW inherits Audi)
	class BMW extends Audi{
		public void speed() {
			System.out.println("speed");
		}
		public void accelerator() {
			System.out.println("accelerator");
		}
	}
	
	//Mahindra inherits vehicle -> Hierarchial(Mahindra and Audi are two childs of vehicle)
	class Mahindra extends vehicle{
		public void sunroof() {
			System.out.println("sunroof");
		}
		public void engine() {
			System.out.println("engine");
		}
	}
	
	public class Types_of_Inheritance {
		public static void main(String args[]) {
		
	System.out.println("------vehicle-------");
	vehicle v = new vehicle();
	v.brand();
	v.color();
	
	System.out.println("-----audi-----");
	Audi audi = new Audi();
	audi.brand();
	audi.color();
	audi.brake();
	audi.clutch();
	
	System.out.println("-----bmw-----");
	BMW bmw = new BMW();
	bmw.brand();
	bmw.speed();
	bmw.brake();
	bmw.clutch();
	bmw.speed();
	bmw.accelerator();
	
	System.out.println("-----mahindra-----");
	Mahindra mahindra = new Mahindra();
	mahindra.brand();
	mahindra.color();
	mahindra.sunroof();
	mahindra.engine();
	
	}	
	
}
