class TravelAgencyExecutor {

	public static void main(String[] args) {
	
		TravelAgency agency = new TravelAgency();

		agency.addPlace("Goa");
		agency.addPlace("Manali");
		agency.addPlace("Shimla");
		agency.addPlace("Darjeeling");
		agency.addPlace("Ooty");
		agency.addPlace("Munnar");
		agency.addPlace("Kodaikanal");
		agency.addPlace("Pondicherry");
		agency.addPlace("Mysore");
		agency.addPlace("Hampi");
		agency.addPlace("Kochi");
		agency.addPlace("Leh-Ladakh");
		agency.addPlace("Agra");
		agency.addPlace("Delhi");
		agency.addPlace("Jaipur");
		agency.addPlace("Udaipur");
		agency.addPlace("Kolkata");

		agency.getPlaces();
		
		int placeByIndex = 3;
		String place1 = agency.getPlaceByIndex(placeByIndex);
		System.out.println("\nThe place in index " + placeByIndex + " is: " + place1);
		
		String indexByPlace = "Ooty";
		int index = agency.getIndexByPlaceName(indexByPlace);
		System.out.println("\nThe index of " + indexByPlace + " is: " + index);
		
		boolean updatedPlace = agency.updatePlace("Goa", "Goa Beach");
		System.out.println("\nThe updated place is: " + updatedPlace);
		
		agency.getPlaces();
		
		boolean deletedPlace = agency.deletePlace("Mysore");
		System.out.println("\nThe deleted place is: " + deletedPlace);
		
		agency.getPlaces();
		
		System.out.println("\nThe place names array values..");
		String places[] = {
			"Goa", "Manali", "Shimla", "Darjeeling", "Ooty",
			"Munnar", "Kodaikanal", "Pondicherry", "Mysore", "Hampi",
			"Kochi", "Leh-Ladakh", "Agra", "Delhi", "Jaipur",
			"Udaipur", "Kolkata"};
		agency.createPlaces(places, 17);
		
		agency.getPlaces();
	}
}