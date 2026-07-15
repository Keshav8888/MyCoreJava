package core.basics;

class Person{
	 private String name,gender,address;
	  private int age,salary;
	  
	  //parameterized constructor 
	  public Person(String name, int age,String address, String gender, int salary) {
			this.name = name;
			this.age = age;
			this.gender = gender;
			this.salary = salary;
			this.address=address;
		}

		public void setName(String name) {
			this.name = name;
		}
		public void setAge(int age) {
			this.age = age;
		}
		public void setGender(String gender) {
			this.gender = gender;
		}
		public void setSalary(int salary) {
			this.salary = salary;
		}
		public void setAddress(String address) {
			this.address = address;
		}
		
		public String getName() {
			return name;
		}
	  	public int getAge() {
			return age;
		}
	  	public String getGender() {
			return gender;
		}
	  	public int getSalary(){
			return salary;
		}
	  	public String getAddress(){
			return address;
		}
	  	
//		public void print() {
//			System.out.println("Name is: " + name);
//			System.out.println("Age is: " + age);
//			System.out.println("Gender is: " + gender);
//			System.out.println("Salary is: " + salary);
//			System.out.println("Address is:"+ address);
//			System.out.println();
//		}

	  
}

public class Getter_Setter {
	public static void main(String[] args) {
		
		Person ansh = new Person("Ansh", 20,"delhi", "male", 50000);
		ansh.setName("Ansh Kumar");
		ansh.setAge(21);
		ansh.setAddress("DELHI");
		ansh.setGender("M");
		ansh.setSalary(50001);
		System.out.println("Name is: "+ ansh.getName());
		System.out.println("Age is: "+ ansh.getAge());
		System.out.println("Address is: "+ ansh.getAddress());
		System.out.println("Gender is: "+ ansh.getGender());
		System.out.println("Salary is: "+ ansh.getSalary());
		System.out.println("-----------");
		

		Person vikas = new Person("Vikas", 30,"up", "male", 60000);
		vikas.setName("Vikas Kumar");
		vikas.setAge(31);
		vikas.setAddress("UP");
		vikas.setGender("M");
		vikas.setSalary(60001);
		System.out.println("Name is: "+ vikas.getName());
		System.out.println("Age is: "+ vikas.getAge());
		System.out.println("Address is: "+ vikas.getAddress());
		System.out.println("Gender is: "+ vikas.getGender());
		System.out.println("Salary is: "+ vikas.getSalary());
		System.out.println("-----------");

		
		Person anoop = new Person("Anoop", 40,"bihar", "male", 70000);
		anoop.setName("Anoop Kumar");
		anoop.setAge(41);
		anoop.setAddress("BIHAR");
		anoop.setGender("M");
		anoop.setSalary(70001);
		System.out.println("Name is: "+ anoop.getName());
		System.out.println("Age is: "+ anoop.getAge());
		System.out.println("Address is: "+ anoop.getAddress());
		System.out.println("Gender is: "+ anoop.getGender());
		System.out.println("Salary is: "+ anoop.getSalary());
		System.out.println("-----------");

		Person akash = new Person("Akash", 50,"mumbai", "male", 80000);
		akash.setName("Akash Kumar");
		akash.setAge(51);
		akash.setAddress("MUMBAI");
		akash.setGender("M");
		akash.setSalary(80001);
		System.out.println("Name is: "+ akash.getName());
		System.out.println("Age is: "+ akash.getAge());
		System.out.println("Address is: "+ akash.getAddress());
		System.out.println("Gender is: "+ akash.getGender());
		System.out.println("Salary is: "+ akash.getSalary());
		System.out.println("-----------");
		
		Person vikram = new Person("Vikram", 60,"haryana", "male", 90000);
		vikram.setName("Vikram Kumar");
		vikram.setAge(61);
		vikram.setAddress("HARYANA");
		vikram.setGender("M");
		vikram.setSalary(90001);
		System.out.println("Name is: "+ vikram.getName());
		System.out.println("Age is: "+ vikram.getAge());
		System.out.println("Address is: "+ vikram.getAddress());
		System.out.println("Gender is: "+ vikram.getGender());
		System.out.println("Salary is: "+ vikram.getSalary());

	}

}
