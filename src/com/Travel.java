package com;

public class Travel {
	
	// 1st method to check whether driver is a car driver
	public boolean isCarDriver(Driver driver) {
		if (driver.getCategory().equalsIgnoreCase("Car")) {
			return true;
		} else {
			return false;
		}
	}
	
//	public boolean isCarDriver2(Driver driver) {
//	return driver.getCategory().equalsIgnoreCase("Car");
//} // Just for validation purpose
	
	// this method to check whether Driver ID is unique or not
	public boolean isDriverIdUnique(Driver[] drivers, int driverId) {
		for (int i=0; i<drivers.length; i++) {
			if (drivers[i].getDriverId() == driverId) {
				return false;
			}
		}
		return true;
	}
	
	// 2nd method to retrieve driver by Driver ID
	public String retriveByDriverId(Driver[] drivers, int driverId) {
		
		for (int i=0; i<drivers.length; i++) {
			if(drivers[i] != null && drivers[i].getDriverId() == driverId) {
				String driverDetails = ("Driver name is "+drivers[i].getDriverName()+" belonging to the category "+drivers[i].getCategory()+" traveled "+drivers[i].getTotalDistance()+" KM so far");
				return driverDetails;
			}
		}
		return "Driver not found";
	}
	
	// 3rd method to count drivers belonging to category
	public int retriveCountOfDriver(Driver[] drivers, String category) {
		int count = 0;
		
		for (int i=0; i<drivers.length; i++) {
			if (drivers[i] != null && drivers[i].getCategory().equalsIgnoreCase(category)) {
				count++;
			}
		}
		return count;
	}
	
	// 4th method to retrieve all drivers belonging to category
	public Driver[] retriveDriver(Driver[] drivers, String category) {
		Driver[] result = new Driver[drivers.length];
		int j=0;
		
		for (int i=0; i<drivers.length; i++) {
			if (drivers[i] != null && drivers[i].getCategory().equalsIgnoreCase(category)) {
				result[j]=drivers[i];
				j++;
			}
		}
		return result;
	}
	
	// 5th method to retrieve the driver who traveled max distance
	public Driver retriveMaximumDistanceTravelledDriver(Driver[] drivers) {
		Driver maxDriver = drivers[0];
		
		for (int i=1; i<drivers.length; i++) {
			if (drivers[i] != null || drivers[i].getTotalDistance() > maxDriver.getTotalDistance()) {
				maxDriver = drivers[i];
			}
		}
		return maxDriver;
	}
	
	public Driver createDriver(Driver[] drivers, int driverId, String driverName,
			String category, double totalDistance) {

		if (!isDriverIdUnique(drivers, driverId)) {
			System.out.println("Driver ID " + driverId+ " is already present. Please give a unique Driver ID.");
			return null;
		}

		Driver driver = new Driver(driverId, driverName, category, totalDistance);
		return driver;
	}
}
