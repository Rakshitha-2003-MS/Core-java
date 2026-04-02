class GoaExecutor {

	public static void main(String[] args) {
	
		Goa goa = new Goa();

		goa.addBeach("Calangute Beach");
		goa.addBeach("Baga Beach");
		goa.addBeach("Anjuna Beach");
		goa.addBeach("Vagator Beach");
		goa.addBeach("Candolim Beach");
		goa.addBeach("Sinquerim Beach");
		goa.addBeach("Colva Beach");
		goa.addBeach("Benaulim Beach");
		goa.addBeach("Cavelossim Beach");
		goa.addBeach("Palolem Beach");
		goa.addBeach("Morjim Beach");
		goa.addBeach("Ashwem Beach");
		goa.addBeach("Agonda Beach");
		goa.addBeach("Varca Beach");
		goa.addBeach("Majorda Beach");
		goa.addBeach("Arpora Beach");
		goa.addBeach("Tiracol Beach");
		goa.addBeach("Caranzalem Beach");
		goa.addBeach("Merces Beach");

		goa.getBeachNames();
		
		int beachByIndex = 9;
		String beach1 = goa.getBeachByIndex(beachByIndex);
		System.out.println("\nThe beach in index " + beachByIndex + " is: " + beach1);
		
		String indexByBeach = "Baga Beach";
		int index = goa.getIndexByBeachName(indexByBeach);
		System.out.println("\nThe index of " + indexByBeach + " is: " + index);
		
		boolean updatedBeach = goa.updateBeach("Calangute Beach", "Calangute Beach Goa");
		System.out.println("\nThe updated beach is: " + updatedBeach);
		
		goa.getBeachNames();
		
		boolean deletedBeach = goa.deleteBeach("Anjuna Beach");
		System.out.println("\nThe deleted beach is: " + deletedBeach);
		
		goa.getBeachNames();
		
		System.out.println("\nThe beach names array values..");
		
		String beachNames[] = {
			"Calangute Beach", "Baga Beach", "Anjuna Beach", "Vagator Beach", "Candolim Beach",
			"Sinquerim Beach", "Colva Beach", "Benaulim Beach", "Cavelossim Beach", "Palolem Beach", 
			"Morjim Beach", "Ashwem Beach", "Agonda Beach", "Varca Beach", "Majorda Beach", 
			"Arpora Beach", "Tiracol Beach", "Caranzalem Beach", "Merces Beach"};
		goa.createBeachNames(beachNames, 19);
		
		goa.getBeachNames();
	}
}