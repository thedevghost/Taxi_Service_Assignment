package TaxiService;
import java.util.Scanner;

public class RideBookingApp {

	 public static void main(String[] args) {
	
	 Scanner sc = new Scanner(System.in);
	 double amount = 0;
	 System.out.println("==============BOOK YOUR TAXI==============");
	 System.out.println("1.Car");
	 System.out.println("2.Auto");
	 System.out.println("Enter your prefferd Vehicle :");
	 System.out.println("==========================================");
	 System.out.println();
	 int vehicleChoice = sc.nextInt();
	 
	 System.out.println("Enter the distance :");
	 double distance = sc.nextDouble();
	 
	 
	 Vehicle vehicle;
	 switch(vehicleChoice) {
	 
	 case 1: 
		     vehicle =new Car("KL 05 A 3697","JANSEN");
		     vehicle.startRide(distance);
		     amount = vehicle.calculateFare(distance);
		     break;
	 case 2:
		     vehicle =new Auto("KL 03 E 7001","TOBIN");
		     vehicle.startRide(distance);
		     amount = vehicle.calculateFare(distance);
		     break;
	default:
		    System.out.println("Enter a Valid Input !");
		    break;
	 }
	 
	  
	 System.out.println("-+-+-+-+-+-+-+SELECT YOUR PAYMENT METHOD+-+-+-+-+-+-+-+-");
	  
	 System.out.println("1.UPI");
	 System.out.println("2.CASH");
	 System.out.println("-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-");
	 System.out.println();
	 int paymentChoice = sc.nextInt();
	
	 PaymentMethod pay;
	 
	 switch(paymentChoice) {
	 
	 case 1 :
		     pay = new PayUpi();
		     pay.pay(amount);
		     break;
		     
	 case 2 :
		     pay = new PayCash();
		     pay.pay(amount);
		     break;
		     
		
	 default :
		     
		     System.out.println("Enter a Valid Input !");
		     break;
		     
	 }
	 System.out.println("BOOKING COMPLETED SUCCESSFULLY..!");
	
	sc.close();
	 
}
	
}
