package interface_wali_item;


interface Jay{
	public abstract void love();
					void party();
}

interface Bhusan{
	public abstract void love();
					void party();
}

interface Amit{
	public abstract void love();
					void party();
}

class PushpaRaj{
	void banglow() {
		System.out.println("Bada Banglow");
	}
	
	void gold() {
		System.out.println("100kg gold");
	}
}

class Siddhi extends PushpaRaj implements Jay,Bhusan,Amit{
	@Override
	public void love() {
		System.out.println("Siddi Controlling hearts");
	}
	
	@Override
	public void party() {
		System.out.println("Siddhi controlling parties");
	}
}
public class BirthDayParty {
	public static void main(String[] args) {
		Jay j1 = new Siddhi();
		j1.party();
		j1.love();
		
		System.out.println("-----------------");
		
		Bhusan b1 = new Siddhi();
		b1.love();
		b1.party();
		
		System.out.println("--------------------");
		
		Siddhi s1 = new Siddhi();
		s1.banglow();
		s1.gold();
		s1.love();
		s1.party();
	}
}
