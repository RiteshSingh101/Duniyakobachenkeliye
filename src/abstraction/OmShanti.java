package abstraction;

abstract class Jumanji extends Object{
	int a; // non-static global variable
	
	public Jumanji(int a) {
		//constructor
		this.a = a;
		System.out.println("1 inside Jumanji const "+a);
	}
	
	abstract void game(); // abstract method
}

class Rock extends Jumanji{
	int b;
	
	public Rock(int a,int b) {
		super(a);
		this.b = b;
		System.out.println("2 inside Rock const "+b);
	}
	
	@Override
	void  game() {
		System.out.println("Playing games in jungle");
	}
}

public class OmShanti {
	public static void main(String[] args) {
		System.out.println("Main Start");
		Rock r1 = new Rock(10,20);
		r1.a = 10;
		r1.b = 20;
		System.out.println("Main End");
	}
}
