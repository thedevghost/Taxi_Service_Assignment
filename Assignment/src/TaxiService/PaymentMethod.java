package TaxiService;

public interface PaymentMethod {

	public void pay(double amount);
}

class PayUpi implements PaymentMethod{
	
	@Override
	public void pay(double amount) {
		System.out.println("The fare Rs "+ amount +" paid using UPI");
	}
	
}

class PayCash implements PaymentMethod{
	
	@Override
	public void pay(double amount) {
		System.out.println("The fare Rs "+ amount + " paid using CASH");
	}
	
}

