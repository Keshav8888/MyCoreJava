package core.basics;

interface Vehicle{
	public abstract void startEngine();
	public abstract void turnOffEngine();
}
interface Car{
	public static final double PI_VALUE=3.14; //java constants

	public abstract void run();
	public abstract void device();
	default public void playMusic() {   //default methods
		System.out.println("Car.playMusic()");
	}
	public static void price() {  //static methods
		System.out.println("Car.price()");
	}
}
class SUV{
	public void m1() {
		System.out.println("SUV.m1()");
	}
}
class Swift extends SUV implements Car,Vehicle{	
	@Override
	public void run() {
		System.out.println("Swift.run()");
	}
	@Override
	public void device() {
		System.out.println("Swift.device()");
	}
	@Override
	public void startEngine() {
		System.out.println("Swift.startEngine()");
	}
	@Override
	public void turnOffEngine() {
		System.out.println("Swift.turnOffEngine()");
	}
	@Override
	public void playMusic() {
		System.out.println("Swift.playMusic()");
	}
	public void price() {
		System.out.println("Swift.price()");
	}
}
public class Abstraction_Interfaces {
	public static void main(String[] args) {
		Swift s=new Swift();
		s.startEngine();
		s.turnOffEngine();
		s.run();
		s.device();
		s.playMusic();
		s.price();
		s.m1();
		
		System.out.println(Car.PI_VALUE);
	}

}
