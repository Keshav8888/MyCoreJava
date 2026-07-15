package core.basics;

class DataBase
{
//Early Instantiation(Eager Loading)
//	private DataBase()
//	{
//		System.out.println("private database");
//	}
	
//	private static DataBase instance = new DataBase();
//	
//	public static DataBase getInstance()
//	{
//		return instance;
//	}
	
//	Lazy Instantiation(Lazy Loading)
	private DataBase()
	{
		System.out.println("private database");
	}
	
	private static DataBase instance = null;
	
	public static DataBase getInstance()
	{
		if(instance==null) {
			instance=new DataBase();
		}
		return instance;
	}
}

public class Singleton_Class  {

	public static void main(String[] args) {
		DataBase d1 =  DataBase.getInstance();
		DataBase d2 =  DataBase.getInstance();
		DataBase d3 =  DataBase.getInstance();
		
		System.out.println(d1);
		System.out.println(d2);
		System.out.println(d3);
		
	}

}
