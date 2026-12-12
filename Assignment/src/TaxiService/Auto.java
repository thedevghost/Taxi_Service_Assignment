package TaxiService;

class Auto extends Vehicle {
	
	  Auto(String vehicleNo ,String driverName){
			 super(vehicleNo , driverName);
		 }
		 
		 double carMinRate = 20;
	    
		@Override 
		public  void startRide(double distance) {
			 
			 System.out.println("The Trip is "+ distance +"km long");
			 System.out.println("Vehicle Number : "+ getVehicleNo());
			 System.out.println("Driver Name : "+ getDriverName());
		 }
		 @Override
		public double calculateFare(double distance) {
			 double amount = carMinRate * distance;
			 System.out.println("The Trip Fare is  : Rs"+ carMinRate * distance);
			 return amount;
		 }
	
}
