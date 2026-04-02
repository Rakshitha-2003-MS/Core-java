class AirAsiaExecutor {

	public static void main(String[] args) {
	
		AirAsia air = new AirAsia();

		air.addPassenger("Amit Sharma");
		air.addPassenger("Priya Patel");
		air.addPassenger("Rahul Mehta");
		air.addPassenger("Sneha Reddy");
		air.addPassenger("Vikas Kumar");
		air.addPassenger("Anjali Gupta");
		air.addPassenger("Nikhil Jain");
		air.addPassenger("Kavita Verma");
		air.addPassenger("Rohan Desai");
		air.addPassenger("Meera Singh");
		air.addPassenger("Aditya Nair");
		air.addPassenger("Shweta Bhatia");
		air.addPassenger("Karan Malhotra");
		air.addPassenger("Pooja Iyer");
		air.addPassenger("Manoj Pillai");
		air.addPassenger("Divya Menon");
		air.addPassenger("Siddharth Rao");
		air.addPassenger("Ritu Joshi");
		air.addPassenger("Vinayak Das");
		air.addPassenger("Tanvi Choudhary");
		air.addPassenger("Arun Prasad");
		air.addPassenger("Neha Mathur");
		air.addPassenger("Rajesh Kapoor");
		air.addPassenger("Swati Sharma");
		air.addPassenger("Harish Kumar");
		air.addPassenger("Mayuri Rao");
		air.addPassenger("Rakesh Singh");
		air.addPassenger("Shivani Patel");
		air.addPassenger("Raghav Malhotra");
		air.addPassenger("Naina Desai");

		air.getPassenger();
		
		int passengerByIndex = 14;
		String passenger1 = air.getPassengerByIndex(passengerByIndex);
		System.out.println("\nThe passenger in index " + passengerByIndex + " is: " + passenger1);
		
		String indexByPassenger = "Rahul Mehta";
		int index = air.getIndexByPassengerName(indexByPassenger);
		System.out.println("\nThe index of " + indexByPassenger + " is: " + index);
		
		boolean updatedPassenger = air.updatePassenger("Amit Sharma", "Amit S Sharma");
		System.out.println("\nThe updated passenger is: " + updatedPassenger);
		
		air.getPassenger();
		
		boolean deletedPassenger = air.deletePassenger("Sneha Reddy");
		System.out.println("\nThe deleted passenger is: " + deletedPassenger);
		
		air.getPassenger();
		
		
		System.out.println("\nThe passenger array values..");
		String passengers[] = {"Ravi Kumar", "Priya Sharma", "Arjun Reddy", "Ananya Patel", "Vikram Singh",
							"Neha Gupta", "Siddharth Menon", "Kavya Nair", "Rahul Mishra", "Pooja Joshi",
							"Aditya Verma", "Shreya Iyer", "Amit Desai", "Divya Bhat", "Rohan Mehta",
							"Anjali Rao", "Manoj Pillai", "Swati Kapoor", "Harsh Agarwal", "Meera Malhotra",
							"Abhishek Saxena", "Naina Chatterjee", "Rajiv Shah", "Sneha Yadav", "Tarun Kumar",
							"Kriti Rao", "Suresh Menon", "Ishita Desai", "Vishal Patel", "Lakshmi Iyer"};
		air.createPassengers(passengers, 30);
		
		air.getPassengers();
	}
}