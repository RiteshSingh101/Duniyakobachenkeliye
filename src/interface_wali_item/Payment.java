package interface_wali_item;


interface Upi{
	void upipaymt();
	
	default void cancel() {
		System.out.println("upi paymt cancel");
	}
}

interface Card{
	void cardpaymt();
	
	default void cancel() {
		System.out.println("card paymt cancel");
	}
}

interface Cash{
	void cashpaymt();
	
	default void cancel() {
		System.out.println("Cash paymt cancel");
	}
	
}

public class Payment implements Upi,Card,Cash{
	@Override
	public void upipaymt() {
		System.out.println("upipayment is done..");
	}
	
	@Override
	public void cardpaymt() {
		System.out.println("cardpayment is done..");
	}
	
	@Override
	public void cashpaymt() {
		System.out.println("cashpayment is done..");
	}
	
	@Override
	public void cancel() {
		// TODO Auto-generated method stub
		Card.super.cancel();
	}
	

	public static void main(String[] args) {
		Payment p1 = new Payment();
		p1.cardpaymt();
		p1.upipaymt();
		p1.cashpaymt();
		p1.cancel();
	}
}
