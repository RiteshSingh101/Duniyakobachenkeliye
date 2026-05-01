package abstraction;

abstract class Me{
	abstract void show(String name);
	
	void display() {
		System.out.println("First abstract class");
	}
	
	static void myEx() {
		System.out.println("I am Ritesh Ex Gf");
	}
	
	static String address() {
		System.out.println("This is my address");
		return "CHS APP 02";
	}
	
}

class MyGf extends Me{
	void show(String name) {
		System.out.println("I am Ritesh GirlFriend "+name);
	}
}
public class Toxic {
	public static void main(String[] args) {
		//Me m1 = new Me();
		//Cannot instantiate the type Me
		//Cannot create an object of abstract class
		
		MyGf g1 = new MyGf();
		g1.display();
		g1.show("Ritesh");
		//g1.myEx();
		Me.myEx();
		Me.address();
		System.out.println(Me.address());
		
	}
}
