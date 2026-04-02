class EmiratesExecutor{

	public static void main(String[] flights){
	
		Emirates flightName = new Emirates();
		
		flightName.createFlightName("Airbus A380-800");
		flightName.createFlightName("Boeing 777-300ER");
		flightName.createFlightName("Boeing 777-200LR");
		flightName.createFlightName("Airbus A350-900");
		flightName.createFlightName("Boeing 777F");
		
		flightName.getFlightName();
		
		String flightNames[] = {"\nAirbus A380-800", "Boeing 777-300ER", "Boeing 777-200LR", "Airbus A350-900", "Boeing 777F"};
		flightName.createFlightNames(flightNames, 5);
		
		flightName.getFlightNames();
	}
}

	
	