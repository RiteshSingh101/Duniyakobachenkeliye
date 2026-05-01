package interface_wali_item;


interface Tarzan{
	public static final int n = 80;
						int m = 90;
    //automatically variables are public,static & final
	
	public abstract void jump();
					void race();
	//automatically methods are public and abstarct
}

class Raj implements Tarzan{
	@Override
	public void jump() {
		System.out.println("Jumping....");
	}
	
	@Override
	public void race() {	
		System.out.println("Racing....");
	}
}

class Everest { // concrete class
	int x = 55;
	
	void fight() {
		System.out.println("Fighting....");
	}
}
public class GaramMasala {
	public static void main(String[] args) {
		System.out.println("Main Start");
		System.out.println(Tarzan.m);
		System.out.println(Tarzan.n);
		
		System.out.println(new Everest().x);
		new Everest().fight();
		System.out.println("Main End");
	}
}
