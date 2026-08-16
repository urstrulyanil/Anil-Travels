package com;


public class TestDriver {


	public static void main(String[] args) {
		
		Driver d1 = new Driver(101, "Sudhagar", "Car", 4200.9);
		System.out.println("Driver ID : "+d1.getDriverId());
		System.out.println("Driver Name : "+d1.getDriverName());
		System.out.println("Driver Category : "+d1.getCategory());
		System.out.println("Distance travelled by driver : "+d1.getTotalDistance());
		System.out.println();

		Driver d2 = new Driver();
		d2.setDriverId(102);
		d2.setDriverName("Ram");
		d2.setCategory("Auto");
		d2.setTotalDistance(23000.4);

		System.out.println("Driver ID : "+d2.getDriverId());
		System.out.println("Driver Name : "+d2.getDriverName());
		System.out.println("Driver Category : "+d2.getCategory());
		System.out.println("Distance travelled by driver : "+d2.getTotalDistance());
		System.out.println();
		System.out.println("--------------------------------------------------");

		Travel travel = new Travel();
		System.out.println(travel.isCarDriver(d1));
		System.out.println(travel.isCarDriver(d2));

//		System.out.println(travel.isCarDriver2(d1));
//		System.out.println(travel.isCarDriver2(d2)); // Just for validation purpose
		System.out.println("--------------------------------------------------");

		Driver[] drivers = new Driver[5];
		drivers[0] = d1;
		drivers[1] = d2;
		drivers[2] = new Driver(103,"Kumar","Lorry",62078.7);
		drivers[3] = new Driver(104,"Sasi","Auto",32678.2);
		drivers[4] = new Driver(105,"Siva","Car",52863.4);
		System.out.println(travel.retriveByDriverId(drivers, 101));
		System.out.println(travel.retriveByDriverId(drivers, 102));
		System.out.println(travel.retriveByDriverId(drivers, 103));
		System.out.println(travel.retriveByDriverId(drivers, 104));
		System.out.println(travel.retriveByDriverId(drivers, 109));
		System.out.println(travel.retriveByDriverId(drivers, 105));
		System.out.println("--------------------------------------------------");

		int carDrivers = travel.retriveCountOfDriver(drivers, "Car");
		System.out.println("Count of car drivers : "+carDrivers);
		int lorryDrivers = travel.retriveCountOfDriver(drivers, "Lorry");
		System.out.println("Count of lorry drivers : "+lorryDrivers);
		int autoDrivers = travel.retriveCountOfDriver(drivers, "Auto");
		System.out.println("Count of auto drivers : "+autoDrivers);
		System.out.println("--------------------------------------------------");

		Driver[] result = travel.retriveDriver(drivers, "Car");
		for (int i=0; i<result.length; i++) {
			if (result[i]!=null) {
				System.out.println(result[i]);
			}
		}
		Driver[] result1 = travel.retriveDriver(drivers, "Auto");
		for (int i=0; i<result1.length; i++) {
			if (result1[i]!=null) {
				System.out.println(result1[i]);
			}
		}
		Driver[] result2 = travel.retriveDriver(drivers, "Lorry");
		for (int i=0; i<result2.length; i++) {
			if (result2[i]!=null) {
				System.out.println(result2[i]);
			}
		}
		System.out.println("--------------------------------------------------");
		
		Driver maxDriver = travel.retriveMaximumDistanceTravelledDriver(drivers);
		System.out.println(maxDriver);
		
	}

}
