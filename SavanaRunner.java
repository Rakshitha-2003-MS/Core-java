class SavanaRunner{
     
	public static void main(String[] args){
	    System.out.println("----Main Started----");
		 
		Savana savana = new Savana();
		 
		SavanaVehicle firstVehicle = new SavanaVehicle();
		firstVehicle.setVehicleId(1001);
		firstVehicle.setModel("Savana 2500 Cargo");
		firstVehicle.setEngine("4.8L V8");
		firstVehicle.setTransmission("Automatic");
		firstVehicle.setSeating("3 Seats");
		firstVehicle.setPrice(139000.0);
		firstVehicle.setDriveType("RWD");
		firstVehicle.setFuelType("Petrol");
		boolean firstAdded = savana.addVehicle(firstVehicle);
		System.out.println(firstAdded);

		SavanaVehicle secondVehicle = new SavanaVehicle();
		secondVehicle.setVehicleId(1002);
		secondVehicle.setModel("Savana 3500 Cargo");
		secondVehicle.setEngine("6.6L V8");
		secondVehicle.setTransmission("Automatic");
		secondVehicle.setSeating("3 Seats");
		secondVehicle.setPrice(149000.0);
		secondVehicle.setDriveType("RWD");
		secondVehicle.setFuelType("Petrol");
		boolean secondAdded = savana.addVehicle(secondVehicle);
		System.out.println(secondAdded);

		SavanaVehicle thirdVehicle = new SavanaVehicle();
		thirdVehicle.setVehicleId(1003);
		thirdVehicle.setModel("Savana 3500 Passenger");
		thirdVehicle.setEngine("6.6L V8");
		thirdVehicle.setTransmission("Automatic");
		thirdVehicle.setSeating("15 Seats");
		thirdVehicle.setPrice(159000.0);
		thirdVehicle.setDriveType("RWD");
		thirdVehicle.setFuelType("Petrol");
		boolean thirdAdded = savana.addVehicle(thirdVehicle);
		System.out.println(thirdAdded);

		SavanaVehicle fourthVehicle = new SavanaVehicle();
		fourthVehicle.setVehicleId(1004);
		fourthVehicle.setModel("Savana Express 2500");
		fourthVehicle.setEngine("4.3L V6");
		fourthVehicle.setTransmission("Automatic");
		fourthVehicle.setSeating("12 Seats");
		fourthVehicle.setPrice(125000.0);
		fourthVehicle.setDriveType("RWD");
		fourthVehicle.setFuelType("Gasoline");
		boolean fourthAdded = savana.addVehicle(fourthVehicle);
		System.out.println(fourthAdded);

		SavanaVehicle fifthVehicle = new SavanaVehicle();
		fifthVehicle.setVehicleId(1005);
		fifthVehicle.setModel("Savana Cargo XL");
		fifthVehicle.setEngine("6.0L V8");
		fifthVehicle.setTransmission("6-Speed Auto");
		fifthVehicle.setSeating("2 Seats");
		fifthVehicle.setPrice(145000.0);
		fifthVehicle.setDriveType("RWD");
		fifthVehicle.setFuelType("Petrol");
		boolean fifthAdded = savana.addVehicle(fifthVehicle);
		System.out.println(fifthAdded);

		SavanaVehicle sixthVehicle = new SavanaVehicle();
		sixthVehicle.setVehicleId(1006);
		sixthVehicle.setModel("Savana Passenger 12");
		sixthVehicle.setEngine("4.8L V8");
		sixthVehicle.setTransmission("Automatic");
		sixthVehicle.setSeating("12 Seats");
		sixthVehicle.setPrice(152000.0);
		sixthVehicle.setDriveType("RWD");
		sixthVehicle.setFuelType("Petrol");
		boolean sixthAdded = savana.addVehicle(sixthVehicle);
		System.out.println(sixthAdded);

		SavanaVehicle seventhVehicle = new SavanaVehicle();
		seventhVehicle.setVehicleId(1007);
		seventhVehicle.setModel("Savana 2500 Extended");
		seventhVehicle.setEngine("5.3L V8");
		seventhVehicle.setTransmission("Automatic");
		seventhVehicle.setSeating("5 Seats");
		seventhVehicle.setPrice(135000.0);
		seventhVehicle.setDriveType("RWD");
		seventhVehicle.setFuelType("Gasoline");
		boolean seventhAdded = savana.addVehicle(seventhVehicle);
		System.out.println(seventhAdded);

		SavanaVehicle eighthVehicle = new SavanaVehicle();
		eighthVehicle.setVehicleId(1008);
		eighthVehicle.setModel("Savana Commercial");
		eighthVehicle.setEngine("6.6L V8");
		eighthVehicle.setTransmission("Heavy Duty Auto");
		eighthVehicle.setSeating("3 Seats");
		eighthVehicle.setPrice(155000.0);
		eighthVehicle.setDriveType("RWD");
		eighthVehicle.setFuelType("Petrol");
		boolean eighthAdded = savana.addVehicle(eighthVehicle);
		System.out.println(eighthAdded);

		SavanaVehicle ninthVehicle = new SavanaVehicle();
		ninthVehicle.setVehicleId(1009);
		ninthVehicle.setModel("Savana School Bus");
		ninthVehicle.setEngine("6.0L V8");
		ninthVehicle.setTransmission("Automatic");
		ninthVehicle.setSeating("14 Seats");
		ninthVehicle.setPrice(148000.0);
		ninthVehicle.setDriveType("RWD");
		ninthVehicle.setFuelType("Petrol");
		boolean ninthAdded = savana.addVehicle(ninthVehicle);
		System.out.println(ninthAdded);

		SavanaVehicle tenthVehicle = new SavanaVehicle();
		tenthVehicle.setVehicleId(1010);
		tenthVehicle.setModel("Savana Shuttle");
		tenthVehicle.setEngine("4.8L V8");
		tenthVehicle.setTransmission("Automatic");
		tenthVehicle.setSeating("10 Seats");
		tenthVehicle.setPrice(142000.0);
		tenthVehicle.setDriveType("RWD");
		tenthVehicle.setFuelType("Gasoline");
		boolean tenthAdded = savana.addVehicle(tenthVehicle);
		System.out.println(tenthAdded);

		SavanaVehicle eleventhVehicle = new SavanaVehicle();
		eleventhVehicle.setVehicleId(1011);
		eleventhVehicle.setModel("Savana 3500 HD");
		eleventhVehicle.setEngine("6.6L V8");
		eleventhVehicle.setTransmission("6-Speed Auto");
		eleventhVehicle.setSeating("3 Seats");
		eleventhVehicle.setPrice(162000.0);
		eleventhVehicle.setDriveType("RWD");
		eleventhVehicle.setFuelType("Petrol");
		boolean eleventhAdded = savana.addVehicle(eleventhVehicle);
		System.out.println(eleventhAdded);

		SavanaVehicle twelfthVehicle = new SavanaVehicle();
		twelfthVehicle.setVehicleId(1012);
		twelfthVehicle.setModel("Savana Passenger XL");
		twelfthVehicle.setEngine("5.3L V8");
		twelfthVehicle.setTransmission("Automatic");
		twelfthVehicle.setSeating("15 Seats");
		twelfthVehicle.setPrice(158000.0);
		twelfthVehicle.setDriveType("RWD");
		twelfthVehicle.setFuelType("Petrol");
		boolean twelfthAdded = savana.addVehicle(twelfthVehicle);
		System.out.println(twelfthAdded);

		SavanaVehicle thirteenthVehicle = new SavanaVehicle();
		thirteenthVehicle.setVehicleId(1013);
		thirteenthVehicle.setModel("Savana Delivery");
		thirteenthVehicle.setEngine("4.3L V6");
		thirteenthVehicle.setTransmission("Automatic");
		thirteenthVehicle.setSeating("2 Seats");
		thirteenthVehicle.setPrice(118000.0);
		thirteenthVehicle.setDriveType("RWD");
		thirteenthVehicle.setFuelType("Gasoline");
		boolean thirteenthAdded = savana.addVehicle(thirteenthVehicle);
		System.out.println(thirteenthAdded);

		SavanaVehicle fourteenthVehicle = new SavanaVehicle();
		fourteenthVehicle.setVehicleId(1014);
		fourteenthVehicle.setModel("Savana Crew Van");
		fourteenthVehicle.setEngine("6.0L V8");
		fourteenthVehicle.setTransmission("Automatic");
		fourteenthVehicle.setSeating("8 Seats");
		fourteenthVehicle.setPrice(138000.0);
		fourteenthVehicle.setDriveType("RWD");
		fourteenthVehicle.setFuelType("Petrol");
		boolean fourteenthAdded = savana.addVehicle(fourteenthVehicle);
		System.out.println(fourteenthAdded);

		SavanaVehicle fifteenthVehicle = new SavanaVehicle();
		fifteenthVehicle.setVehicleId(1015);
		fifteenthVehicle.setModel("Savana Tourer");
		fifteenthVehicle.setEngine("6.6L V8");
		fifteenthVehicle.setTransmission("Automatic");
		fifteenthVehicle.setSeating("12 Seats");
		fifteenthVehicle.setPrice(154000.0);
		fifteenthVehicle.setDriveType("RWD");
		fifteenthVehicle.setFuelType("Petrol");
		boolean fifteenthAdded = savana.addVehicle(fifteenthVehicle);
		System.out.println(fifteenthAdded);

		SavanaVehicle sixteenthVehicle = new SavanaVehicle();
		sixteenthVehicle.setVehicleId(1016);
		sixteenthVehicle.setModel("Savana Maxi Taxi");
		sixteenthVehicle.setEngine("4.8L V8");
		sixteenthVehicle.setTransmission("Automatic");
		sixteenthVehicle.setSeating("11 Seats");
		sixteenthVehicle.setPrice(141000.0);
		sixteenthVehicle.setDriveType("RWD");
		sixteenthVehicle.setFuelType("Gasoline");
		boolean sixteenthAdded = savana.addVehicle(sixteenthVehicle);
		System.out.println(sixteenthAdded);

		SavanaVehicle seventeenthVehicle = new SavanaVehicle();
		seventeenthVehicle.setVehicleId(1017);
		seventeenthVehicle.setModel("Savana Utility");
		seventeenthVehicle.setEngine("5.3L V8");
		seventeenthVehicle.setTransmission("6-Speed Auto");
		seventeenthVehicle.setSeating("5 Seats");
		seventeenthVehicle.setPrice(132000.0);
		seventeenthVehicle.setDriveType("RWD");
		seventeenthVehicle.setFuelType("Petrol");
		boolean seventeenthAdded = savana.addVehicle(seventeenthVehicle);
		System.out.println(seventeenthAdded);

		SavanaVehicle eighteenthVehicle = new SavanaVehicle();
		eighteenthVehicle.setVehicleId(1018);
		eighteenthVehicle.setModel("Savana Long Wheelbase");
		eighteenthVehicle.setEngine("6.6L V8");
		eighteenthVehicle.setTransmission("Automatic");
		eighteenthVehicle.setSeating("15 Seats");
		eighteenthVehicle.setPrice(160000.0);
		eighteenthVehicle.setDriveType("RWD");
		eighteenthVehicle.setFuelType("Petrol");
		boolean eighteenthAdded = savana.addVehicle(eighteenthVehicle);
		System.out.println(eighteenthAdded);

		SavanaVehicle nineteenthVehicle = new SavanaVehicle();
		nineteenthVehicle.setVehicleId(1019);
		nineteenthVehicle.setModel("Savana Fleet Van");
		nineteenthVehicle.setEngine("4.8L V8");
		nineteenthVehicle.setTransmission("Automatic");
		nineteenthVehicle.setSeating("3 Seats");
		nineteenthVehicle.setPrice(136000.0);
		nineteenthVehicle.setDriveType("RWD");
		nineteenthVehicle.setFuelType("Gasoline");
		boolean nineteenthAdded = savana.addVehicle(nineteenthVehicle);
		System.out.println(nineteenthAdded);

		savana.getVehicleDetails();
	
		System.out.println("----Main Ended----");
	 }
}