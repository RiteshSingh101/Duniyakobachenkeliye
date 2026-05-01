package abstraction;

abstract class Jeevan{
	public abstract void urvashi();
	
	public abstract void neemka();
	
	public abstract void mohini();
	
	protected abstract void narad();
	
	Jeevan(){
		System.out.println("This is Constructor method Jeevan");
	}
}

class Ritesh extends Jeevan{
	public void urvashi() {
		System.out.println("Dance");
	}

	@Override
	public void neemka() {
		System.out.println("Extra Studies");
	}

	@Override
	public void mohini() {
		System.out.println("Cricket");
	}

	@Override
	public void narad() {
		System.out.println("Boxing");
	}
}

abstract class Lecture extends Jeevan{
	@Override
	public void neemka() {
		System.out.println("neemka ke sath Biology class");
	}
}

class Biology extends Lecture{
	@Override
	public void neemka() {
		System.out.println("Neemka ke Stha Biology class");
	}

	@Override
	public void urvashi() {
		System.out.println("Urvashi aaj me neemka ke sath bussy hu");
	}

	@Override
	public void mohini() {
		System.out.println("Mohini aaj me neemka ke sath bussy hu");
		
	}

	@Override
	public void narad() {
		System.out.println("App abhi apna kaam kijiye");
	}
}
public class Swarg {
	public static void main(String[] args) {
		Ritesh r1 = new Ritesh();
		r1.narad();
		r1.neemka();
		r1.mohini();
		r1.urvashi();
		
		System.out.println("--------------");
		
		Biology b1 = new Biology();
		b1.mohini();
		b1.neemka();
		b1.urvashi();
		b1.narad();
			
	
	}
}
