package com;

public class Driver {

	private int driverId;
	private String driverName;
	private String category;
	private double totalDistance;

	public Driver() {
	}

	public Driver(int driverId, String driverName, String category, double totalDistance) {
		this.driverId = driverId;
		this.driverName = driverName;
		setCategory(category);
		this.totalDistance = totalDistance;
	}

	public int getDriverId() {
		return driverId;
	}

	public void setDriverId(int driverId) {
		this.driverId = driverId;
	}

	public String getDriverName() {
		return driverName;
	}

	public void setDriverName(String driverName) {
		this.driverName = driverName;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		if (category.equalsIgnoreCase("Car") || category.equalsIgnoreCase("Auto") || category.equalsIgnoreCase("Lorry")) {
			this.category = category;
		} else {
			System.out.println("Invalid category! Category should be Auto, Car or Lorry");
		}
	}

	public double getTotalDistance() {
		return totalDistance;
	}

	public void setTotalDistance(double totalDistance) {
		this.totalDistance = totalDistance;
	}

	@Override
	public String toString() {
		return "Driver [driverId=" + driverId + ", driverName=" + driverName + ", category=" + category
				+ ", totalDistance=" + totalDistance + "]";
	}
}
