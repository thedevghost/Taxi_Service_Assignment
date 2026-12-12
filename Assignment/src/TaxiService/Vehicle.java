package TaxiService;

public abstract class Vehicle {
private String vehicleNo;
private String driverName;

public Vehicle(String vehicleNo , String driverName) {
	this.vehicleNo = vehicleNo;
	this.driverName =driverName;
}


public String getVehicleNo() {
	return vehicleNo;
}
public String getDriverName() {
	return driverName;
}


public void setNo(String vNumber) {
	vehicleNo = vNumber;
	}
public void setDriverName(String dName) {
	driverName = dName;
	}




  abstract void startRide(double distance);
  abstract double calculateFare(double distance);


}
