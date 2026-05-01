package abstraction;


abstract class SwargSe{
	abstract void ramba();
	abstract void uravshi();
	abstract void meenka();
	
	void narad() {
		System.out.println("Narayan narayan");
	}
}

abstract class Indra extends SwargSe{
	@Override
	void ramba() {
		System.out.println("Ramba ke sath Salsa");
	}
	
	@Override
	void uravshi() {
		System.out.println("Urvashi ke sath Garba");
	}
}

class Ritek extends Indra{
	@Override
	void meenka() {
		System.out.println("Meenka se sath Study");
	}
}

public class JeevanChakra {
	public static void main(String[] args) {
		Ritek r1 = new  Ritek();
		r1.narad();
		r1.uravshi();
		r1.meenka();
		r1.ramba();
		
	}
}
