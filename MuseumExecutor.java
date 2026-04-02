class MuseumExecutor {

	public static void main(String[] args) {
	
		Museum museum = new Museum();

		museum.addHistoricalMonument("Taj Mahal");
		museum.addHistoricalMonument("Red Fort");
		museum.addHistoricalMonument("Qutub Minar");
		museum.addHistoricalMonument("Hampi Ruins");
		museum.addHistoricalMonument("Khajuraho Temples");
		museum.addHistoricalMonument("Konark Sun Temple");
		museum.addHistoricalMonument("Ajanta Caves");
		museum.addHistoricalMonument("Ellora Caves");
		museum.addHistoricalMonument("Mysore Palace");
		museum.addHistoricalMonument("Gateway of India");
		museum.addHistoricalMonument("Charminar");
		museum.addHistoricalMonument("Victoria Memorial");
		museum.addHistoricalMonument("Hyderabad Golconda");
		museum.addHistoricalMonument("Mehrangarh Fort");
		museum.addHistoricalMonument("Hawa Mahal");
		museum.addHistoricalMonument("Amer Fort");

		museum.getHistoricalMonuments();
		
		int monumentByIndex = 7;
		String monument1 = museum.getHistoricalMonumentByIndex(monumentByIndex);
		System.out.println("\nThe monument in index " + monumentByIndex + " is: " + monument1);
		
		String indexByMonument = "Red Fort";
		int index = museum.getIndexByMonumentName(indexByMonument);
		System.out.println("\nThe index of " + indexByMonument + " is: " + index);
		
		boolean updatedMonument = museum.updateHistoricalMonument("Taj Mahal", "Taj Mahal India");
		System.out.println("\nThe updated monument is: " + updatedMonument);
		
		museum.getHistoricalMonuments();
		
		boolean deletedMonument = museum.deleteHistoricalMonument("Charminar");
		System.out.println("\nThe deleted monument is: " + deletedMonument);
		
		museum.getHistoricalMonuments();
		
		System.out.println("\nThe historical monument names array values..");
		
		String historicalMonuments[] = {"Taj Mahal", "Red Fort", "Qutub Minar", "Hampi Ruins", "Khajuraho Temples", "Konark Sun Temple", "Ajanta Caves", "Ellora Caves", "Mysore Palace", "Gateway of India", "Charminar", "Victoria Memorial", "Hyderabad Golconda", "Mehrangarh Fort", "Hawa Mahal", "Amer Fort"};
		museum.createHistoricalMonuments(historicalMonuments, 16);
		
		museum.getHistoricalMonuments();
	}
}